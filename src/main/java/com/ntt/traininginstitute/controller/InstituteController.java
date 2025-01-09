package com.ntt.traininginstitute.controller;

import com.ntt.traininginstitute.entity.Faculty;
import com.ntt.traininginstitute.entity.Feedback;
import com.ntt.traininginstitute.entity.Institute;
import com.ntt.traininginstitute.service.InstituteService;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/institute")
public class InstituteController {
	@Autowired
	private InstituteService instituteService;

	@PostMapping("/login")
	public ResponseEntity<Institute> login(@RequestBody Institute institute) {
		System.out.println("Institute Login page");
		Institute loggedInInstitute = instituteService.login(institute.getInstituteName(), institute.getPassword());
		if (loggedInInstitute != null) {
			return ResponseEntity.ok(loggedInInstitute);
		}
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
	}

	@PostMapping("/register")
	public ResponseEntity<Institute> register(@RequestBody Institute institute) {
		Institute registeredInstitute = instituteService.register(institute);
		if (registeredInstitute != null) {
			return ResponseEntity.status(HttpStatus.CREATED).body(registeredInstitute);
		}
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
	}

	@GetMapping("/viewRequests/{instituteName}")
	public ResponseEntity<List<Object[]>> viewRequests(@PathVariable String instituteName) {
		List<Object[]> requests = instituteService.getStudentNameAndRequestMessageByInstituteName(instituteName);
		if (requests != null && !requests.isEmpty()) {
			return ResponseEntity.ok(requests);
		}
		return ResponseEntity.noContent().build();
	}

	@PutMapping("/respondRequest")
	public ResponseEntity<String> respondRequest(@RequestBody Map<String, Object> payload) {
		Long requestId = Long.valueOf(payload.get("requestId").toString());
		String responseMessage = payload.get("responseMessage").toString();

		boolean isResponded = instituteService.respondToRequest(requestId, responseMessage);
		if (isResponded) {
			return ResponseEntity.ok("Response submitted successfully");
		}
		return ResponseEntity.badRequest().body("Failed to submit response");

	}

	@PostMapping("/insertFacultyData")
	public ResponseEntity<String> insertFacultyData(@RequestBody Faculty faculty) {
		instituteService.insertFacultyData(faculty);
		return ResponseEntity.ok("Faculty data inserted successfully");
	}

	@GetMapping("/viewFeedback/{instituteName}")
	public ResponseEntity<List<Feedback>> viewFeedback(@PathVariable String instituteName) {
		List<Feedback> feedbackList = instituteService.getFeedbackByInstituteName(instituteName);
		return ResponseEntity.ok(feedbackList);
	}

	@PutMapping("/updateProfile")
	public ResponseEntity<String> updateProfile(@RequestBody Institute institute) {
		instituteService.updateInstituteProfile(institute);
		return ResponseEntity.ok("Profile updated successfully");
	}

	@PutMapping("/resetPassword")
	public ResponseEntity<String> resetPassword(@RequestBody Map<String, String> passwordData) {
		String instituteName = passwordData.get("instituteName");
		String newPassword = passwordData.get("newPassword");

		boolean isReset = instituteService.resetPassword(instituteName, newPassword);
		if (isReset) {
			return ResponseEntity.ok("Password reset successfully");
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Failed to reset password");
		}
	}

}
