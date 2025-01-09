package com.ntt.traininginstitute;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.ntt.traininginstitute.entity.Student;

public class StudentTest {

    private Student student;

    @BeforeEach
    public void setUp() {
        student = new Student();
    }

    @Test
    public void testGetSetStudentId() {
        Long studentId = 1000L;
        student.setStudentId(studentId);
        assertEquals(studentId, student.getStudentId());
    }

    @Test
    public void testGetSetName() {
        String name = "John Doe";
        student.setName(name);
        assertEquals(name, student.getName());
    }

    @Test
    public void testGetSetQualification() {
        String qualification = "BSc Computer Science";
        student.setQualification(qualification);
        assertEquals(qualification, student.getQualification());
    }

    @Test
    public void testGetSetPassword() {
        String password = "password123";
        student.setPassword(password);
        assertEquals(password, student.getPassword());
    }

    @Test
    public void testGetSetContactNumber() {
        String contactNumber = "123-456-7890";
        student.setContactNumber(contactNumber);
        assertEquals(contactNumber, student.getContactNumber());
    }

    @Test
    public void testGetSetAddress() {
        String address = "123 Main St";
        student.setAddress(address);
        assertEquals(address, student.getAddress());
    }

    @Test
    public void testGetSetEmailId() {
        String emailId = "john.doe@example.com";
        student.setEmailId(emailId);
        assertEquals(emailId, student.getEmailId());
    }

    @Test
    public void testToString() {
        student.setStudentId(1000L);
        student.setName("John Doe");
        student.setQualification("BSc Computer Science");
        student.setPassword("password123");
        student.setContactNumber("123-456-7890");
        student.setAddress("123 Main St");
        student.setEmailId("john.doe@example.com");

        String expectedToString = "Student [userId=1000, name=John Doe, qualification=BSc Computer Science, password=password123, contactNumber=123-456-7890, address=123 Main St, emailId=john.doe@example.com]";
        assertEquals(expectedToString, student.toString());
    }
}

