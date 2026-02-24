package com.all.model;

public class XyzAdmins {
private String Email;
private String Password;
public XyzAdmins() {
	// TODO Auto-generated constructor stub
}
public XyzAdmins(String email, String password) {
	super();
	Email = email;
	Password = password;
}
public String getEmail() {
	return Email;
}
public void setEmail(String email) {
	Email = email;
}
public String getPassword() {
	return Password;
}
public void setPassword(String password) {
	Password = password;
}
@Override
public String toString() {
	return "XyzAdmins [Email=" + Email + ", Password=" + Password + "]";
}

}
