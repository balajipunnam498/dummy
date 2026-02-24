<%@ page import="java.util.*" %>
<%@ page import="com.all.model.*" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Complaints</title>
</head>
<body>
<table border="1" style="text-align: center;">
<tr>
<th>ComplaintId</th>
<th>Email</th>
<th>Complaint</th>
<th>Flat Number</th>
<th>Date</th>
<th>Phone Number</th>
<th>Status</th>
<%
List<Complaint> complaints=(List<Complaint>)session.getAttribute("allComplaints");
for(Complaint complaint : complaints){
%>
<tr>
<td><%= complaint.getComId() %></td>
<td><%= complaint.getEmail() %></td>
<td><%= complaint.getComplient() %></td>
<td><%= complaint.getHouseNo() %></td>
<td><%= complaint.getDate()%></td>
<td><%= complaint.getPhoneNumber() %></td>
<td><%= complaint.getStatus()%></td>
</tr>
<%} %>
</table>
</body>
</html>