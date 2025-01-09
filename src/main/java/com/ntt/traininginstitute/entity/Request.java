package com.ntt.traininginstitute.entity;

import javax.persistence.*;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;

@Entity
public class Request {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "student_seq")
	@GenericGenerator(name = "student_seq", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator", parameters = {
			@Parameter(name = "sequence_name", value = "student_sequence"),
			@Parameter(name = "initial_value", value = "1000"), @Parameter(name = "increment_size", value = "1") })

	private long RequestId;

	public long getRequestId() {
		return RequestId;
	}

	public void setRequestId(long requestId) {
		RequestId = requestId;
	}

	private String studentName;

	public String getStudentName() {
		return studentName;
	}

	public void setStudentId(String studentname) {
		studentName = studentname;
	}

	private String instituteName;

	private String requestMessage;

	@Column(columnDefinition = "varchar(255) default 'Pending'")
	private String responseMessage;

	public String getInstituteName() {
		return instituteName;
	}

	public void setInstituteName(String instituteName) {
		this.instituteName = instituteName;
	}

	public String getRequestMessage() {
		return requestMessage;
	}

	public void setRequestMessage(String requestMessage) {
		this.requestMessage = requestMessage;
	}

	public String getResponseMessage() {
		return responseMessage;
	}

	public void setResponseMessage(String responseMessage) {
		this.responseMessage = responseMessage;
	}

	@Override
	public String toString() {
		return "Request [RequestId=" + RequestId + ", StudentName=" + studentName + ", instituteName=" + instituteName
				+ ", requestMessage=" + requestMessage + ", responseMessage=" + responseMessage + "]";
	}

}
