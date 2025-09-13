package com.springJpa.HospitalManagment.entity;

import com.springJpa.HospitalManagment.entity.type.AuthProviderType;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "app_user",indexes = {
        @Index(name = "idx_provider_id_provider_type", columnList = "providerId,providerType")
})
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String username;

    private String password;

    private String providerId;
    @Enumerated(EnumType.STRING)
    private AuthProviderType providerType;



    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }


}
