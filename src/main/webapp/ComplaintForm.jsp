<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Complaint Form</title>
</head>
<body>
<h4 style="text-align: center">Fill The Details...</h4>
<form action="ComplaintServlet" method="post" style="text-align: center;"> 
<%String email=request.getParameter("email"); %>
<input type="hidden" value="<%=email%>" name="email">
<label>Complaint Subject : </label>
<input type="text" name="Complaint" placeholder="eg:WaterProblem"><br><br>
<label>Your House Number : </label>
<input type="text" name="HouseNo" placeholder="eg:1-140"><br><br>
<label>Date issue faced : </label>
<input type="date" name="Date"><br><br>
<label>Phone Number</label>
<input type="text" name="Phonenumber"><br><br>
<input type="hidden" name="status" value="Complaint Submitted">
<input type="submit" value="Submit Your Complaint">
</form>
</body>
</html>