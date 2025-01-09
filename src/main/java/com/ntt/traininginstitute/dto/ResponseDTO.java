package com.ntt.traininginstitute.dto;

public class ResponseDTO {
    private String studentName;
    private String instituteName;
    private String responseMessage;

    public ResponseDTO(String studentName, String instituteName, String responseMessage) {
        this.studentName = studentName;
        this.instituteName = instituteName;
        this.responseMessage = responseMessage;
    }

    // Getters and Setters
    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getInstituteName() {
        return instituteName;
    }

    public void setInstituteName(String instituteName) {
        this.instituteName = instituteName;
    }

    public String getResponseMessage() {
        return responseMessage;
    }

    public void setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
    }
}
