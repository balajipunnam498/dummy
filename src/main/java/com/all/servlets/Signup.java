package com.all.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.all.dao.XyzUsersDao;
import com.all.model.XyzUsers;

/**
 * Servlet implementation class Signup
 */
@WebServlet("/Signup")
public class Signup extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	String email = request.getParameter("email");
	String password = request.getParameter("password");
	XyzUsers user = new XyzUsers(email, password);
	XyzUsersDao saveUser= new XyzUsersDao();
	saveUser.saveUsers(user);
	RequestDispatcher requestDispatcher = request.getRequestDispatcher("index.html");
	requestDispatcher.forward(request, response);
	}

}
