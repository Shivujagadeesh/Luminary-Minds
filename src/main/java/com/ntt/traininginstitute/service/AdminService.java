package com.ntt.traininginstitute.service;

import com.ntt.traininginstitute.entity.Admin;
import com.ntt.traininginstitute.entity.Feedback;
import com.ntt.traininginstitute.entity.Institute;
import com.ntt.traininginstitute.entity.Student;
import com.ntt.traininginstitute.repository.AdminRepository;
import com.ntt.traininginstitute.repository.FeedbackRepository;
import com.ntt.traininginstitute.repository.InstituteRepository;
import com.ntt.traininginstitute.repository.StudentRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {
	
    @Autowired
    private AdminRepository adminRepository;
    
    @Autowired
    private InstituteRepository instituteRepository;
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private FeedbackRepository feedbackRepository;

    public Admin authenticate(int adminId, String password) {
        Admin admin = adminRepository.findByAdminId(adminId);
        if (admin != null && admin.getPassword().equals(password)) {
            return admin;
        }
        return null;
    }
    
    public List<Institute> getAllInstitutes() {
    	
    	return instituteRepository.findAll(); }
    
    
    public boolean deleteInstituteByName(String instituteName) {
        Institute institute = instituteRepository.findByInstituteName(instituteName);
        if (institute != null) {
            instituteRepository.delete(institute);
            return true;
        }
        return false;
    }
     
    
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    
    public List<Feedback> getAllFeedback() {
    	return feedbackRepository.findAll(); }

    
    public boolean resetPassword(int adminId, String newPassword) {
        Admin admin = adminRepository.findByAdminId(adminId);
        if (admin != null) {
            admin.setPassword(newPassword);
            adminRepository.save(admin);
            return true;
        }
        return false;
    }


}
