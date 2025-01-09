package com.ntt.traininginstitute;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.ntt.traininginstitute.entity.Feedback;

import java.util.Date;

public class FeedbackTest {

    private Feedback feedback;

    @BeforeEach
    public void setUp() {
        feedback = new Feedback();
    }

    @Test
    public void testGetSetId() {
        Long id = 1L;
        feedback.setId(id);
        assertEquals(id, feedback.getId());
    }

    @Test
    public void testGetSetStudentName() {
        String studentName = "Alice";
        feedback.setStudentName(studentName);
        assertEquals(studentName, feedback.getStudentName());
    }

    @Test
    public void testGetSetInstituteName() {
        String instituteName = "NTT Training Institute";
        feedback.setInstituteName(instituteName);
        assertEquals(instituteName, feedback.getInstituteName());
    }

    @Test
    public void testGetSetFeedbackMessage() {
        String feedbackMessage = "Great course!";
        feedback.setFeedbackMessage(feedbackMessage);
        assertEquals(feedbackMessage, feedback.getFeedbackMessage());
    }

    @Test
    public void testGetSetFeedbackDate() {
        Date feedbackDate = new Date();
        feedback.setFeedbackDate(feedbackDate);
        assertEquals(feedbackDate, feedback.getFeedbackDate());
    }

    @Test
    public void testToString() {
        feedback.setId(1L);
        feedback.setStudentName("Alice");
        feedback.setInstituteName("NTT Training Institute");
        feedback.setFeedbackMessage("Great course!");
        feedback.setFeedbackDate(new Date());

        String expectedToString = "Feedback [id=1, studentName=Alice, instituteName=NTT Training Institute, feedbackMessage=Great course!, feedbackDate=" + feedback.getFeedbackDate() + "]";
        assertEquals(expectedToString, feedback.toString());
    }
}
