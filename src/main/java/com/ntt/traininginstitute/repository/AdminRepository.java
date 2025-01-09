package com.ntt.traininginstitute.repository;

import com.ntt.traininginstitute.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminRepository extends JpaRepository<Admin, String> {
	
	Admin findByAdminId(int adminId);
}
