package com.all.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import com.all.dao.ComplaintsDao;
import com.all.model.Complaint;

/**
 * Servlet implementation class ComplaintHistory
 */
@WebServlet("/ComplaintHistory")
public class ComplaintHistory extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 String email = request.getParameter("email");
		 request.setAttribute("email", email);
		 HttpSession session = request.getSession();
		  ComplaintsDao complaint = new ComplaintsDao();
		  List<Complaint> complaints = complaint.getComplaintHistory(email);
		  session.setAttribute("complaints", complaints);
		  RequestDispatcher requestDispatcher = request.getRequestDispatcher("ViewComplaintHistory.jsp");
		  requestDispatcher.forward(request, response);
	}

}
