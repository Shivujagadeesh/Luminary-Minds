package com.ntt.traininginstitute;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.ntt.traininginstitute.entity.Request;

public class RequestTest {

    private Request request;

    @BeforeEach
    public void setUp() {
        request = new Request();
    }

    @Test
    public void testGetSetRequestId() {
        long requestId = 1001L;
        request.setRequestId(requestId);
        assertEquals(requestId, request.getRequestId());
    }

    @Test
    public void testGetSetStudentName() {
        String studentName = "John Doe";
        request.setStudentId(studentName);
        assertEquals(studentName, request.getStudentName());
    }

    @Test
    public void testGetSetInstituteName() {
        String instituteName = "NTT Training Institute";
        request.setInstituteName(instituteName);
        assertEquals(instituteName, request.getInstituteName());
    }

    @Test
    public void testGetSetRequestMessage() {
        String requestMessage = "Please update my contact information.";
        request.setRequestMessage(requestMessage);
        assertEquals(requestMessage, request.getRequestMessage());
    }

    @Test
    public void testGetSetResponseMessage() {
        String responseMessage = "Pending";
        request.setResponseMessage(responseMessage);
        assertEquals(responseMessage, request.getResponseMessage());
    }

    @Test
    public void testToString() {
        request.setRequestId(1001L);
        request.setStudentId("John Doe");
        request.setInstituteName("NTT Training Institute");
        request.setRequestMessage("Please update my contact information.");
        request.setResponseMessage("Pending");

        String expectedToString = "Request [RequestId=1001, StudentName=John Doe, instituteName=NTT Training Institute, requestMessage=Please update my contact information., responseMessage=Pending]";
        assertEquals(expectedToString, request.toString());
    }
}
