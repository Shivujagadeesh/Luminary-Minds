package com.ntt.traininginstitute.controller;

import com.ntt.traininginstitute.dto.ResponseDTO;
import com.ntt.traininginstitute.entity.Feedback;
import com.ntt.traininginstitute.entity.Request;
import com.ntt.traininginstitute.entity.Student;
import com.ntt.traininginstitute.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/student")
public class StudentController {
	@Autowired
	private StudentService studentService;

	@PostMapping("/login")
	public ResponseEntity<Student> login(@RequestBody Student student) {
		System.out.println("Login page");
		Student loggedInStudent = studentService.login(student.getStudentId(), student.getPassword());
		if (loggedInStudent != null) {
			return ResponseEntity.ok(loggedInStudent);
		}
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
	}

	@PostMapping("/register")
	public ResponseEntity<Student> register(@RequestBody Student student) {

		Student registeredStudent = studentService.register(student);
		if (registeredStudent != null) {
			return ResponseEntity.status(HttpStatus.CREATED).body(registeredStudent);
		}
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
	}

	@PutMapping("/updateProfile")
	public ResponseEntity<Student> updateProfile(@RequestBody Student student) {

		System.out.println("update controller");
		Student updatedStudent = studentService.updateProfile(student);
		if (updatedStudent != null) {
			return ResponseEntity.ok(updatedStudent);
		}
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
	}

	@PostMapping("/sendRequest")
	public ResponseEntity<String> sendRequest(@RequestBody Request request) {
		System.out.println("Student Name: " + request.getStudentName());
		System.out.println("Request Message: " + request.getRequestMessage()); // Log other data
		System.out.println("Institute Name: " + request.getInstituteName()); // Log other data

		Request savedRequest = studentService.sendRequest(request);
		if (savedRequest != null) {
			return ResponseEntity.ok("Request sent successfully!");
		}
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Failed to send request");
	}

	@GetMapping("/viewResponses/{studentName}")
	public ResponseEntity<List<ResponseDTO>> viewResponses(@PathVariable String studentName) {
		System.out.println("controller is working  " + studentName);
		List<ResponseDTO> responses = studentService.findResponsesByStudentName(studentName);
		if (responses != null && !responses.isEmpty()) {
			return ResponseEntity.ok(responses);
		}
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
	}

	@PostMapping("/sendFeedback")
	public ResponseEntity<String> sendFeedback(@RequestBody Feedback feedback) {
		Feedback savedFeedback = studentService.saveFeedback(feedback);
		if (savedFeedback != null) {
			return ResponseEntity.ok("Feedback sent successfully!");
		}
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Failed to send feedback");
	}

	@PutMapping("/resetPassword")
	public ResponseEntity<String> resetPassword(@RequestBody Map<String, Object> payload) {
		Long studentId = Long.valueOf(payload.get("studentId").toString());
		String newPassword = payload.get("newPassword").toString();

		boolean isPasswordReset = studentService.resetPassword(studentId, newPassword);
		if (isPasswordReset) {
			return ResponseEntity.ok("Password reset successful");
		}
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Failed to reset password");
	}

}