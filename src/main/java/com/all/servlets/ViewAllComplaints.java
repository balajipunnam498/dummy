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
 * Servlet implementation class ViewAllComplaints
 */
@WebServlet("/ViewAllComplaints")
public class ViewAllComplaints extends HttpServlet {
protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	ComplaintsDao complaints = new ComplaintsDao();
	List<Complaint> allComplaints = complaints.getAllComplaints();
	HttpSession session = request.getSession();
	session.setAttribute("allComplaints", allComplaints);
	RequestDispatcher requestDispatcher = request.getRequestDispatcher("ViewAllComplaints.jsp");
	requestDispatcher.forward(request, response);
	}

}
