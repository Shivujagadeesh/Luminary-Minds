package com.ntt.traininginstitute;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.ntt.traininginstitute.entity.Faculty;

public class FacultyTest {

    private Faculty faculty;

    @BeforeEach
    public void setUp() {
        faculty = new Faculty();
    }

    @Test
    public void testGetSetId() {
        Long id = 1L;
        faculty.setId(id);
        assertEquals(id, faculty.getId());
    }

    @Test
    public void testGetSetInstituteName() {
        String instituteName = "Test Institute";
        faculty.setInstituteName(instituteName);
        assertEquals(instituteName, faculty.getInstituteName());
    }

    @Test
    public void testGetSetFacultyName() {
        String facultyName = "John Doe";
        faculty.setFacultyName(facultyName);
        assertEquals(facultyName, faculty.getFacultyName());
    }

    @Test
    public void testGetSetFacultyQualification() {
        String facultyQualification = "PhD in Computer Science";
        faculty.setFacultyQualification(facultyQualification);
        assertEquals(facultyQualification, faculty.getFacultyQualification());
    }

    @Test
    public void testGetSetFacultyContact() {
        String facultyContact = "123-456-7890";
        faculty.setFacultyContact(facultyContact);
        assertEquals(facultyContact, faculty.getFacultyContact());
    }

    @Test
    public void testToString() {
        faculty.setId(1L);
        faculty.setInstituteName("Test Institute");
        faculty.setFacultyName("John Doe");
        faculty.setFacultyQualification("PhD in Computer Science");
        faculty.setFacultyContact("123-456-7890");
        String expectedToString = "Faculty [id=1, institute=Test Institute, facultyName=John Doe, facultyQualification=PhD in Computer Science, facultyContact=123-456-7890]";
        assertEquals(expectedToString, faculty.toString());
    }
}
