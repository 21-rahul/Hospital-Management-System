package com.springJpa.HospitalManagment.repository;

import com.springJpa.HospitalManagment.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance,Long> {
}
