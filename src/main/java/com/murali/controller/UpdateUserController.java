package com.murali.controller;

import java.io.IOException;

import com.murali.dao.UsersDAO;
import com.murali.model.userModel;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UpdateUserServlet")
public class UpdateUserController extends HttpServlet {
	
       
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
//		System.out.println(request.getParameter("userId"));
		
		int    userId    = Integer.parseInt(request.getParameter("userId"));
		String firstname = request.getParameter("firstname");
		String lastname  = request.getParameter("lastname");
		String username  = request.getParameter("username");
		String email     = request.getParameter("email");
		String password  = request.getParameter("password");
		Long phonenumber = Long.parseLong(request.getParameter("phonenumber"));
		
		userModel usermodel = new userModel(userId,firstname,lastname,username,email,password,phonenumber); 
		UsersDAO userDao = new UsersDAO();
		
		if(userDao.updateUserById(usermodel)) {
			response.sendRedirect("dashboard.jsp?success=User Updated");
		}else {
			response.sendRedirect("edit.jsp? userId="+userId+"&error=Update Failed");
		}
		
	}

}
