package com.ntt.traininginstitute.repository;

import com.ntt.traininginstitute.entity.Institute;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InstituteRepository extends JpaRepository<Institute, String> {
	Institute findByInstituteName(String instituteName);

}
