<%@ page import="com.all.model.*" %>
<%@ page import="java.util.*" language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Status update</title>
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
</tr>
<% 
List<Complaint> complaints=(List<Complaint>)session.getAttribute("complaintsStatus");
for(Complaint com : complaints){
%>
<tr>
<td><%= com.getComId() %></td>
<td><%= com.getEmail() %></td>
<td><%= com.getComplient() %></td>
<td><%= com.getHouseNo() %></td>
<td><%= com.getDate()%></td>
<td><%= com.getPhoneNumber() %></td>
<td><%= com.getStatus()%></td>
<td><a href=ChangeStatus.jsp?id=<%=com.getComId()%>>UpdateStatus</a></td>
</tr>
<%
}
%>
</table>
</body>
</html>