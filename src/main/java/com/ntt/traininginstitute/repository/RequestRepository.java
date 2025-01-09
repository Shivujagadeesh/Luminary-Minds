package com.ntt.traininginstitute.repository;


import com.ntt.traininginstitute.dto.ResponseDTO;
import com.ntt.traininginstitute.entity.Request;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface RequestRepository extends JpaRepository<Request, Long> {
    @Query("SELECT new com.ntt.traininginstitute.dto.ResponseDTO(r.studentName, r.instituteName, r.responseMessage) FROM Request r WHERE r.studentName = :studentName")
    List<ResponseDTO> findResponsesByStudentName(@Param("studentName") String studentName);
    
    //List<Request> findByInstituteName(String instituteName);
    
    @Query("SELECT r.RequestId, r.studentName, r.requestMessage FROM Request r WHERE r.instituteName = :instituteName")
    List<Object[]> findStudentNameAndRequestMessageByInstituteName(@Param("instituteName") String instituteName);
}


