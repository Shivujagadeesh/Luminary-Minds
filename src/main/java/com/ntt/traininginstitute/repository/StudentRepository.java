package com.ntt.traininginstitute.repository;

import com.ntt.traininginstitute.entity.Student;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface StudentRepository extends JpaRepository<Student, String> {
   Student  findByStudentId(Long StudentId);
   
   

    
}
