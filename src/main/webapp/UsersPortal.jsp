<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Portal</title>
</head>
<body>
<%
String email= (String)session.getAttribute("email");
if (email != null) {
    session.setAttribute("email", email);
}
%>
<h3 style="text-align: center;">Wanna raise a Complaint <a href="ComplaintForm.jsp?email=<%=email%>">Click Here</a></h3><br><br><br>
<h3 style="text-align: center;">View Your Complaints <a href="UserComplaints?email=<%=email%>">Click Here</a></h3><br><br><br>
<h3 style="text-align: center;">Update/delete Complaint <a href="UpdateAndDeleteSaveInList?email=<%=email%>">Click Here</a></h3><br><br><br>
<h3 style="text-align: center;">Your Complaint History<a href="ComplaintHistory?email=<%=email%>">Click Here</a></h3><br><br><br>
</body>
</html>