package com.ntt.traininginstitute.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ntt.traininginstitute.entity.Faculty;

public interface FacultyRepository extends JpaRepository<Faculty, Long> {
}
