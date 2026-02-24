package com.all.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.all.dao.XyzAdminsDao;
import com.all.model.XyzAdmins;

/**
 * Servlet implementation class AdminSignup
 */
@WebServlet("/AdminSignup")
public class AdminSignup extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	        String email = request.getParameter("email");
	        String password = request.getParameter("password");

	        // Store in DB (via model and DAO)
	        XyzAdmins admin = new XyzAdmins(email, password);
	        XyzAdminsDao saveAdmin = new XyzAdminsDao();
	        saveAdmin.saveAdmins(admin);

	        // Forward to success page or redirect
	        RequestDispatcher requestDispatcher = request.getRequestDispatcher("index.html");
	        requestDispatcher.forward(request, response);
	    }

}
