package com.all.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.all.dao.XyzAdminsDao;
import com.all.dao.XyzUsersDao;
import com.all.model.XyzAdmins;
import com.all.model.XyzUsers;

/**
 * Servlet implementation class Login
 */
@WebServlet("/Login")
public class Login extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	String email = request.getParameter("email");
	String password = request.getParameter("password");
	XyzAdmins admin= new XyzAdmins(email, password);
	XyzUsers user = new XyzUsers(email, password);
	XyzAdminsDao checkAdmin= new XyzAdminsDao();
	XyzUsersDao checkUser = new XyzUsersDao();
	if(checkAdmin.isValid(admin)) {
		RequestDispatcher requestDispatcher = request.getRequestDispatcher("AdminPortal.jsp");
		requestDispatcher.forward(request, response);
	}else if(checkUser.isValidateUser(user)) {
		HttpSession session = request.getSession();
		session.setAttribute("email", email);
		RequestDispatcher requestDispatcher = request.getRequestDispatcher("UsersPortal.jsp");
		requestDispatcher.forward(request, response);
	}else {
		RequestDispatcher requestDispatcher = request.getRequestDispatcher("index.html");
		requestDispatcher.forward(request, response);
	}
		
	}

}
