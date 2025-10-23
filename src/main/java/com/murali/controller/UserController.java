package com.murali.controller;

import java.io.IOException;

import com.murali.dao.UsersDAO;
import com.murali.model.userModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Register")
public class UserController extends HttpServlet {
	private static final long serialVersionUID = 1L;


    public UserController() {
        // TODO Auto-generated constructor stub
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		System.out.println("hello servlet");
		
		String firstname=request.getParameter("firstname");
		String lastname = request.getParameter("lastname");
		String username = request.getParameter("username");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		Long  phonenumber= Long.parseLong(request.getParameter("phone"));
		
		userModel m = new userModel(1,firstname,lastname,username,email,password,phonenumber);
		UsersDAO userDao = new UsersDAO();
		if(userDao.insertUser(m)) {
			RequestDispatcher r = request.getRequestDispatcher("login.jsp");
			r.include(request, response);
		}else {
			response.sendRedirect("register.jsp?error=registration Failed");
		}
		
//		m.setFirstname(firstname);
//		m.setLastname(lastname);
//		m.setUsername(username);
//		m.setEmail(email);
//		m.setPassword(password);
//		m.setPhonenumber(phonenumber);
//		System.out.println(m);
		
//		UsersDAO s = new UsersDAO();
//		boolean insertuser = s.insertUser(m);
//		System.out.println(insertuser);
//		
//		if(insertuser.equals("Success")) {
//			
//			RequestDispatcher r = request.getRequestDispatcher("/login.jsp");
//			r.include(request, response);
//		}else {
//			RequestDispatcher  r = request.getRequestDispatcher("/register.jsp");
//			r.include(request, response);
//		}
//		
//		String selectUserById = s.selectUserById(m.getUsername());
		
	}

}
