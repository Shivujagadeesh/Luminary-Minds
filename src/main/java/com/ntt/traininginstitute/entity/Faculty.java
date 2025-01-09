package com.ntt.traininginstitute.entity;

import javax.persistence.*;

@Entity
public class Faculty {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String instituteName;

	private String facultyName;
	private String facultyQualification;
	private String facultyContact;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getInstituteName() {
		return instituteName;
	}

	public void setInstituteName(String instituteName) {
		this.instituteName = instituteName;
	}

	public String getFacultyName() {
		return facultyName;
	}

	public void setFacultyName(String facultyName) {
		this.facultyName = facultyName;
	}

	public String getFacultyQualification() {
		return facultyQualification;
	}

	public void setFacultyQualification(String facultyQualification) {
		this.facultyQualification = facultyQualification;
	}

	public String getFacultyContact() {
		return facultyContact;
	}

	public void setFacultyContact(String facultyContact) {
		this.facultyContact = facultyContact;
	}

	@Override
	public String toString() {
		return "Faculty [id=" + id + ", institute=" + instituteName + ", facultyName=" + facultyName
				+ ", facultyQualification=" + facultyQualification + ", facultyContact=" + facultyContact + "]";
	}

}
