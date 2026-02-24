package com.all.model;

public class Complaint {
private int comId;
private String email;
private String complient;
private String houseNo;
private String date;
private String phoneNumber;
private String status;
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	this.status = status;
}
public Complaint(int comId, String email, String complient, String houseNo, String date, String phoneNumber,
		String status) {
	super();
	this.comId = comId;
	this.email = email;
	this.complient = complient;
	this.houseNo = houseNo;
	this.date = date;
	this.phoneNumber = phoneNumber;
	this.status = status;
}
public Complaint(String email, String complient, String houseNo, String date, String phoneNumber, String status) {
	super();
	this.email = email;
	this.complient = complient;
	this.houseNo = houseNo;
	this.date = date;
	this.phoneNumber = phoneNumber;
	this.status = status;
}
public Complaint() {
	// TODO Auto-generated constructor stub
}
public Complaint(String email, String complient, String houseNo, String date, String phoneNumber) {
	super();
	this.email = email;
	this.complient = complient;
	this.houseNo = houseNo;
	this.date = date;
	this.phoneNumber = phoneNumber;
}
public Complaint(int comId, String email, String complient, String houseNo, String date, String phoneNumber) {
	super();
	this.comId = comId;
	this.email = email;
	this.complient = complient;
	this.houseNo = houseNo;
	this.date = date;
	this.phoneNumber = phoneNumber;
}
public int getComId() {
	return comId;
}
public void setComId(int comId) {
	this.comId = comId;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public String getComplient() {
	return complient;
}
public void setComplient(String complient) {
	this.complient = complient;
}
public String getHouseNo() {
	return houseNo;
}
public void setHouseNo(String houseNo) {
	this.houseNo = houseNo;
}
public String getDate() {
	return date;
}
public void setDate(String date) {
	this.date = date;
}
public String getPhoneNumber() {
	return phoneNumber;
}
public void setPhoneNumber(String phoneNumber) {
	this.phoneNumber = phoneNumber;
}
@Override
public String toString() {
	return "Complaint [comId=" + comId + ", email=" + email + ", complient=" + complient + ", houseNo=" + houseNo
			+ ", date=" + date + ", phoneNumber=" + phoneNumber + ", status=" + status + "]";
}
}
