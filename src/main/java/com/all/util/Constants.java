package com.all.util;

public class Constants {
	public static final String URL = "jdbc:mysql://localhost:3306/xyzgatedcommunity";
	public static final String USERNAME = "root";
	public static final String PASSWORD = "Balaji77#*";
	public static final String SAVE_USERS="Insert into xyzusers values(?,?)";
	public static final String 	SAVE_ADMINS="Insert into xyzadmins values (?,?)";
	public static final String GET_USER="select * from xyzusers where email=?";
	public static final String GET_ADMIN="select * from xyzadmins where email=?";
	public static final String SAVE_COMPLAINT="Insert into complaints(email,complient,housenumber,date,phonenumber,status)values(?,?,?,?,?,?)";
	public static final String GET_USER_COMPLAINTS="select * from complaints where email=? and status!='Complaint Resolved'";
	public static final String GET_USER_COMPLAINT_HISTORY="select * from complaints where email=? and status='Complaint Resolved'";
	public static final String DELETE_COMPLAINT="delete from complaints where cmpid=?";
	public static final String GET_COMPLAINT="select * from complaints where cmpid=?";
	public static final String UPDATE_COMPLAINT="update complaints set email=?,complient=?,housenumber=?,date=?,phonenumber=?,status=? where cmpId=?";
	public static final String GET_ALL_COMPLAINTS="select * from complaints where status!='Complaint Resolved'";
}
