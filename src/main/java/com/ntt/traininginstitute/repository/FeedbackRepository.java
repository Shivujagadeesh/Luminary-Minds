package com.ntt.traininginstitute.repository;

import com.ntt.traininginstitute.entity.Feedback;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
	List<Feedback> findByInstituteName(String instituteName);
}
