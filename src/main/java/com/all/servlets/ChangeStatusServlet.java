package com.all.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.all.dao.ComplaintsDao;
import com.all.model.Complaint;

/**
 * Servlet implementation class ChangeStatusServlet
 */
@WebServlet("/ChangeStatusServlet")
public class ChangeStatusServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int comId = Integer.parseInt(request.getParameter("comId"));
		String email = request.getParameter("email");
		String complaint = request.getParameter("Complaint");
		String houseNo = request.getParameter("HouseNo");
		String date = request.getParameter("Date");
		String phonenumber = request.getParameter("Phonenumber");
		String status = request.getParameter("status");
		Complaint com = new Complaint(comId, email, complaint, houseNo, date, phonenumber, status);
	    ComplaintsDao updateComplaint = new ComplaintsDao();
	    updateComplaint.updateComplaint(com);
	    response.sendRedirect("UpdateStatusFormServlet");
	}

}
