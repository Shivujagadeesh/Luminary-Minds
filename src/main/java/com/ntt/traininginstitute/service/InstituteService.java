package com.ntt.traininginstitute.service;

import com.ntt.traininginstitute.entity.Faculty;
import com.ntt.traininginstitute.entity.Feedback;
import com.ntt.traininginstitute.entity.Institute;
import com.ntt.traininginstitute.entity.Request;
import com.ntt.traininginstitute.repository.FacultyRepository;
import com.ntt.traininginstitute.repository.FeedbackRepository;
import com.ntt.traininginstitute.repository.InstituteRepository;
import com.ntt.traininginstitute.repository.RequestRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InstituteService {
	@Autowired
	private InstituteRepository instituteRepository;

	@Autowired
	private FacultyRepository facultyRepository;

	@Autowired
	private RequestRepository requestRepository;

	@Autowired
	private FeedbackRepository feedbackRepository;

	public Institute login(String instituteName, String password) {
		Institute institute = instituteRepository.findByInstituteName(instituteName);
		if (institute != null && institute.getPassword().equals(password)) {
			return institute;
		}
		return null;
	}

	public Institute register(Institute institute) {
		return instituteRepository.save(institute);
	}

	public List<Object[]> getStudentNameAndRequestMessageByInstituteName(String instituteName) {
		return requestRepository.findStudentNameAndRequestMessageByInstituteName(instituteName);
	}

	public boolean respondToRequest(Long requestId, String responseMessage) {
		Request request = requestRepository.findById(requestId).orElse(null);
		if (request != null) {
			request.setResponseMessage(responseMessage);
			requestRepository.save(request);
			return true;
		}
		return false;
	}

	public void insertFacultyData(Faculty faculty) {

		facultyRepository.save(faculty);

	}

	public List<Feedback> getFeedbackByInstituteName(String instituteName) {

		return feedbackRepository.findByInstituteName(instituteName);
	}

	public void updateInstituteProfile(Institute institute) {
		Institute existingInstitute = instituteRepository.findByInstituteName(institute.getInstituteName());
		if (existingInstitute != null) {
			existingInstitute.setAffiliationDate(institute.getAffiliationDate());
			existingInstitute.setAddress(institute.getAddress());
			existingInstitute.setNumberOfSeats(institute.getNumberOfSeats());
			existingInstitute.setNumberOfCourses(institute.getNumberOfCourses());
			instituteRepository.save(existingInstitute);
		}
	}

	public boolean resetPassword(String instituteName, String newPassword) {
		Institute institute = instituteRepository.findByInstituteName(instituteName);
		if (institute != null) {
			institute.setPassword(newPassword);
			instituteRepository.save(institute);
			return true;
		}
		return false;
	}

}
