package com.jp.week13.model;

/*
 * @author - jp
 * @date - 2026-04-17
 * model class for appointment.. holds patient name, phone, email and the rest
 */

public class Appointment {

	private String pname;
	private String phone;
	private String email;
	private String symptoms;
	private String apptDate;
	private String department;
	private String gender;
	private String apptTime;

	public String getPname() {
		return pname;
	}

	public String getPhone() {
		return phone;
	}

	public String getEmail() {
		return email;
	}

	public String getSymptoms() {
		return symptoms;
	}

	public String getApptDate() {
		return apptDate;
	}

	public String getDepartment() {
		return department;
	}

	public String getGender() {
		return gender;
	}

	public String getApptTime() {
		return apptTime;
	}

	public void setPname(String pname) {
		this.pname = pname;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setSymptoms(String symptoms) {
		this.symptoms = symptoms;
	}

	public void setApptDate(String apptDate) {
		this.apptDate = apptDate;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public void setApptTime(String apptTime) {
		this.apptTime = apptTime;
	}

}
