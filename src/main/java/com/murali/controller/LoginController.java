package com.murali.controller;

import java.io.IOException;

import com.murali.dao.UsersDAO;
import com.murali.model.userModel;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/LoginServlet")
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		UsersDAO userDao = new UsersDAO();
		userModel usermodel = userDao.getUserByEmailAndPassword(email,password);
		
		if(usermodel !=null) {
			HttpSession session = request.getSession();
			session.setAttribute("usermodel", usermodel);
			response.sendRedirect("dashboard.jsp");
		}else {
			response.sendRedirect("login.jsp?error=Invalid Credentials");
		}
		
	}

}
