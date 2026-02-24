<%@page import="com.all.model.Complaint"%>
<%@page import="com.all.dao.ComplaintsDao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Change Status</title>
</head>
<body>
<%
int comid = Integer.parseInt(request.getParameter("id"));
ComplaintsDao complaintDao = new ComplaintsDao();
Complaint complaint=complaintDao.getComplaint(comid);
%>
<form action="ChangeStatusServlet" method="post" style="text-align: center;"> 
<input type="hidden" value="<%=complaint.getComId()%>" name="comId">
<input type="hidden" value="<%=complaint.getEmail()%>" name="email">

<input type="hidden" name="Complaint" value="<%=complaint.getComplient()%>"><br><br>

<input type="hidden" name="HouseNo" value="<%=complaint.getHouseNo() %>"><br><br>
<input type="hidden" name="Date" value="<%=complaint.getDate() %>">

<input type="hidden" name="Phonenumber" value="<%=complaint.getPhoneNumber() %>"><br><br>
<label>Status :</label>
<input type="text" name="status" value="<%=complaint.getStatus()%>">
<input type="submit" value="Change Status">
</form>
</body>
</html>