package com.murali.controller;

import java.io.IOException;

import com.murali.dao.UsersDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DeleteUserServlet")
public class DeleteUserController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		  int userId = Integer.parseInt(request.getParameter("id"));

	        UsersDAO userDAO = new UsersDAO();
	        if (userDAO.deleteUserById(userId)) {
	            response.sendRedirect("dashboard.jsp?success=User Deleted");
	        } else {
	            response.sendRedirect("dashboard.jsp?error=Delete Failed");
	        }
		
	//	response.getWriter().append("Served at: ").append(request.getContextPath());
	}

}
