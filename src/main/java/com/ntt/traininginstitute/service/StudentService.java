package com.ntt.traininginstitute.service;

import com.ntt.traininginstitute.dto.ResponseDTO;
import com.ntt.traininginstitute.entity.Feedback;
import com.ntt.traininginstitute.entity.Request;
import com.ntt.traininginstitute.entity.Student;
import com.ntt.traininginstitute.repository.FeedbackRepository;
import com.ntt.traininginstitute.repository.RequestRepository;
import com.ntt.traininginstitute.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private RequestRepository requestRepository;

	@Autowired
	private FeedbackRepository feedbackRepository;

	public Student login(Long long1, String password) {
		Student student = studentRepository.findByStudentId(long1);
		if (student != null && student.getPassword().equals(password)) {
			return student;
		}
		return null;
	}

	public Student register(Student student) {
		return studentRepository.save(student);
	}

	public Student updateProfile(Student student) {
		System.out.println("exicuting service laer");
		// Use the repository method to fetch the existing student by studentId
		System.out.println(student.getStudentId());
		Student existingStudent = studentRepository.findByStudentId(student.getStudentId());

		System.out.println("Getting old student data");

		// Check if the student exists
		if (existingStudent != null) {
			// Update the fields of the existing student
			existingStudent.setName(student.getName());
			existingStudent.setQualification(student.getQualification());
			existingStudent.setContactNumber(student.getContactNumber());
			existingStudent.setAddress(student.getAddress());
			existingStudent.setEmailId(student.getEmailId());

			// Save the updated student back to the database
			return studentRepository.save(existingStudent);
		}

		// If no student is found, return null or handle as per your application logic
		return null;
	}

	// send request
	public Request sendRequest(Request request) {
		System.out.println("saving data  " + request.getInstituteName() + " " + request.getStudentName());
		return requestRepository.save(request);

	}

	// View Response
	public List<ResponseDTO> findResponsesByStudentName(String studentName) {
		return requestRepository.findResponsesByStudentName(studentName);
	}

	// Send Feedback

	public Feedback saveFeedback(Feedback feedback) {
		feedback.setFeedbackDate(new java.util.Date()); // Set the current date
		return feedbackRepository.save(feedback);
	}

	// Reset password

	public boolean resetPassword(Long studentId, String newPassword) {
		Student student = studentRepository.findByStudentId(studentId);
		if (student != null) {
			student.setPassword(newPassword);
			studentRepository.save(student);
			return true;
		}
		return false;
	}

}
