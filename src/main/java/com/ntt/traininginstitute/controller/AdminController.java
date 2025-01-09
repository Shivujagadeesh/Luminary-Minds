package com.ntt.traininginstitute.controller;

import com.ntt.traininginstitute.entity.Admin;
import com.ntt.traininginstitute.entity.Feedback;
import com.ntt.traininginstitute.entity.Institute;
import com.ntt.traininginstitute.entity.Student;
import com.ntt.traininginstitute.service.AdminService;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

	@Autowired
	private AdminService adminService;

	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody Map<String, String> loginData) {
		int adminId = Integer.parseInt(loginData.get("adminId"));
		String password = loginData.get("password");

		Admin admin = adminService.authenticate(adminId, password);
		if (admin != null) {
			return ResponseEntity.ok("Login successful");
		} else {
			return ResponseEntity.status(401).body("Invalid admin ID or password");
		}
	}

	@GetMapping("/viewInstitutes")
	public ResponseEntity<List<Institute>> viewInstitutes() {
		List<Institute> institutes = adminService.getAllInstitutes();
		return ResponseEntity.ok(institutes);
	}

	@DeleteMapping("/deleteInstitute")
	public ResponseEntity<String> deleteInstitute(@RequestBody Map<String, String> instituteData) {
		String instituteName = instituteData.get("instituteName");

		boolean isDeleted = adminService.deleteInstituteByName(instituteName);
		if (isDeleted) {
			return ResponseEntity.ok("Institute deleted successfully");
		} else {
			return ResponseEntity.status(404).body("Institute not found");
		}

	}

	@GetMapping("/viewStudents")
	public ResponseEntity<List<Student>> viewStudents() {
		List<Student> students = adminService.getAllStudents();
		return ResponseEntity.ok(students);
	}

	@GetMapping("/viewFeedback")
	public ResponseEntity<List<Feedback>> viewFeedback() {
		List<Feedback> feedback = adminService.getAllFeedback();
		return ResponseEntity.ok(feedback);
	}

	@PutMapping("/resetPassword")
	public ResponseEntity<String> resetPassword(@RequestBody Map<String, String> passwordData) {
		int adminId = Integer.parseInt(passwordData.get("adminId"));
		String newPassword = passwordData.get("newPassword");

		boolean isReset = adminService.resetPassword(adminId, newPassword);
		if (isReset) {
			return ResponseEntity.ok("Password reset successfully");
		} else {
			return ResponseEntity.status(400).body("Failed to reset password");
		}
	}

}