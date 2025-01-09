package com.ntt.traininginstitute.entity;

import javax.persistence.*;
import java.util.Date;

@Entity
public class Feedback {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String studentName;

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	private String instituteName;

	private String feedbackMessage;

	@Temporal(TemporalType.DATE)
	private Date feedbackDate;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFeedbackMessage() {
		return feedbackMessage;
	}

	public void setFeedbackMessage(String feedbackMessage) {
		this.feedbackMessage = feedbackMessage;
	}

	public Date getFeedbackDate() {
		return feedbackDate;
	}

	public void setFeedbackDate(Date feedbackDate) {
		this.feedbackDate = feedbackDate;
	}

	public String getInstituteName() {
		return instituteName;
	}

	public void setInstituteName(String instituteName) {
		this.instituteName = instituteName;
	}

	@Override
	public String toString() {
		return "Feedback [id=" + id + ", studentName=" + studentName + ", instituteName=" + instituteName
				+ ", feedbackMessage=" + feedbackMessage + ", feedbackDate=" + feedbackDate + "]";
	}

}
