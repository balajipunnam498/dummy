package com.all.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.all.dao.ComplaintsDao;
import com.all.model.Complaint;

/**
 * Servlet implementation class ComplaintServlet
 */
@WebServlet("/ComplaintServlet")
public class ComplaintServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String email = request.getParameter("email");
		String complaint = request.getParameter("Complaint");
		String houseNo = request.getParameter("HouseNo");
		String date = request.getParameter("Date");
		String phonenumber = request.getParameter("Phonenumber");
		String status = request.getParameter("status");
		Complaint saveComplaint = new Complaint(email, complaint, houseNo, date, phonenumber,status);
		ComplaintsDao complaintsDao = new ComplaintsDao();
		complaintsDao.saveComplaint(saveComplaint);
		RequestDispatcher requestDispatcher = request.getRequestDispatcher("UsersPortal.jsp");
		requestDispatcher.forward(request, response);
	}

}
