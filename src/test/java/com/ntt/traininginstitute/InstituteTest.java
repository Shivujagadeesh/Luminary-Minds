package com.ntt.traininginstitute;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.ntt.traininginstitute.entity.Institute;

import java.util.Date;

public class InstituteTest {

    private Institute institute;

    @BeforeEach
    public void setUp() {
        institute = new Institute();
    }

    @Test
    public void testGetSetId() {
        Long id = 1L;
        institute.setId(id);
        assertEquals(id, institute.getId());
    }

    @Test
    public void testGetSetInstituteName() {
        String instituteName = "Test Institute";
        institute.setInstituteName(instituteName);
        assertEquals(instituteName, institute.getInstituteName());
    }

    @Test
    public void testGetSetPassword() {
        String password = "password123";
        institute.setPassword(password);
        assertEquals(password, institute.getPassword());
    }

    @Test
    public void testGetSetAffiliationDate() {
        Date affiliationDate = new Date();
        institute.setAffiliationDate(affiliationDate);
        assertEquals(affiliationDate, institute.getAffiliationDate());
    }

    @Test
    public void testGetSetAddress() {
        String address = "123 Main St";
        institute.setAddress(address);
        assertEquals(address, institute.getAddress());
    }

    @Test
    public void testGetSetNumberOfSeats() {
        int numberOfSeats = 100;
        institute.setNumberOfSeats(numberOfSeats);
        assertEquals(numberOfSeats, institute.getNumberOfSeats());
    }

    @Test
    public void testGetSetNumberOfCourses() {
        int numberOfCourses = 10;
        institute.setNumberOfCourses(numberOfCourses);
        assertEquals(numberOfCourses, institute.getNumberOfCourses());
    }

    @Test
    public void testToString() {
        institute.setId(1L);
        institute.setInstituteName("Test Institute");
        institute.setPassword("password123");
        institute.setAffiliationDate(new Date());
        institute.setAddress("123 Main St");
        institute.setNumberOfSeats(100);
        institute.setNumberOfCourses(10);
        
        String expectedToString = "Institute [id=1, instituteName=Test Institute, password=password123, affiliationDate=" + institute.getAffiliationDate() + ", address=123 Main St, numberOfSeats=100, numberOfCourses=10]";
        assertEquals(expectedToString, institute.toString());
    }
}
