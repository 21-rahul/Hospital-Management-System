package com.springJpa.HospitalManagment.security;

import com.springJpa.HospitalManagment.dto.LoginRequestDto;
import com.springJpa.HospitalManagment.dto.LoginResponseDto;
import com.springJpa.HospitalManagment.dto.SignupResponseDto;
import com.springJpa.HospitalManagment.entity.User;
import com.springJpa.HospitalManagment.entity.type.AuthProviderType;
import com.springJpa.HospitalManagment.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
        );

        User user = (User) authentication.getPrincipal();

        String token = authUtil.generateAccessToken(user);

        return new LoginResponseDto(token, user.getId());
    }

    public User signUpInternal(LoginRequestDto signupResponseDto, AuthProviderType authProviderType,String providerId){
        User user = userRepository.findByUsername(signupResponseDto.getUsername()).orElse(null);
        if(user != null) throw new IllegalArgumentException("User already exists");
        user = User.builder().username(signupResponseDto.getUsername()).build();
        if(authProviderType == AuthProviderType.EMAIL){
            user.setPassword(passwordEncoder.encode(signupResponseDto.getPassword()));
        }
        return userRepository.save(user);
    }

    //login controller
    public SignupResponseDto signup(LoginRequestDto signupRequestDto){
//        User user = userRepository.findByUsername(signupResponseDto.getUsername()).orElse(null);
//        if(user != null) throw new IllegalArgumentException("User already exists");
//        String encodedPassword = passwordEncoder.encode(signupResponseDto.getPassword());
//        user = userRepository.save(User.builder().username(signupResponseDto.getUsername()).password(encodedPassword).build());
        User user = signUpInternal(signupRequestDto,AuthProviderType.EMAIL,null);
        return new SignupResponseDto(user.getId(),user.getUsername());
    }


    @Transactional
    public ResponseEntity<LoginResponseDto> handleOAuth2LoginRequest(OAuth2User oAuth2User, String registrationId){
        //fetch provider type and provider id
        // save the providertype and id info with user
        // if the user has an account: directly login
        // otherwise first signup and then login
        AuthProviderType providerType = authUtil.getProviderTypeFromRegistrationId(registrationId); //providerType
        String providerId = authUtil.determineProviderIdFromOAuth2User(oAuth2User, registrationId); //providerId
        User user = userRepository.findByProviderIdAndProviderType(providerId,providerType).orElse(null);
        String email = oAuth2User.getAttribute("email");
        User emailUser = userRepository.findByUsername(email).orElse(null);

        if(user == null && emailUser == null){
            //signup flow
            String username = authUtil.determineUsernameFromOAuth2User(oAuth2User,registrationId,providerId);
            user = signUpInternal(new LoginRequestDto(username,null),providerType,providerId);
        } else if(user !=null ){
            //login flow
            if(email != null && !email.isBlank() && !email.equals(user.getUsername())){
                user.setUsername(email);
                userRepository.save(user);
            }
        }else{
            //user is null and emailUser is not null
            throw new BadCredentialsException("This email is already registered with provider "+emailUser.getProviderType());
        }

        LoginResponseDto loginResponseDto = new LoginResponseDto(authUtil.generateAccessToken(user),user.getId());
        return ResponseEntity.ok(loginResponseDto);
    }

}
