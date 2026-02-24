<%@page import="com.all.model.Complaint"%>
<%@page import="com.all.dao.ComplaintsDao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Form</title>
</head>
<body>
<%
int comid = Integer.parseInt(request.getParameter("id"));
ComplaintsDao complaintDao = new ComplaintsDao();
Complaint complaint=complaintDao.getComplaint(comid);
%>
<form action="UpdateServlet" method="post" style="text-align: center;"> 
<input type="hidden" value="<%=complaint.getComId()%>" name="comId">
<input type="hidden" value="<%=complaint.getEmail()%>" name="email">
<label>Complaint Subject : </label>
<input type="text" name="Complaint" value="<%=complaint.getComplient()%>"><br><br>
<label>Your House Number : </label>
<input type="text" name="HouseNo" value="<%=complaint.getHouseNo() %>"><br><br>
<input type="hidden" name="Date" value="<%=complaint.getDate() %>">
<label>Phone Number</label>
<input type="text" name="Phonenumber" value="<%=complaint.getPhoneNumber() %>"><br><br>
<input type="hidden" name="status" value="Complaint Submitted">
<input type="submit" value="Submit Your Complaint">
</form>
</body>
</html>