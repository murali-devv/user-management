package com.murali.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.murali.model.userModel;
import com.murali.utility.DBConnection;

public class UsersDAO implements UsersInterface{
		String insertData = "insert into userDetails2 (firstname,lastname,username,email,passwords,phone) values(?,?,?,?,?,?)";
		String selectUserById ="select * from userDetails2 where userId =? ";
		
		String deleteUserByid = "delete from userDetails2 where userId=?";
		
		Connection con;

		 String status;
	
		 userModel usermodel =null;
		 
		    public userModel getUserByEmailAndPassword(String email, String password) {
		        
		        String sql = "SELECT * FROM userDetails2 WHERE email = ? AND passwords = ?";

		        try (Connection conn = DBConnection.getConnection();
		             PreparedStatement stmt = conn.prepareStatement(sql)) {

		            stmt.setString(1, email);
		            stmt.setString(2, password);
		            ResultSet rs = stmt.executeQuery();

		            if (rs.next()) {
		                usermodel = new userModel();
		                usermodel.setUserId(rs.getInt("userId"));
		                usermodel.setFirstname(rs.getString("firstname"));
		                usermodel.setLastname(rs.getString("lastname"));
		                usermodel.setUsername(rs.getString("username"));
		                usermodel.setEmail(rs.getString("email"));
		                usermodel.setPassword(rs.getString("passwords"));
		                usermodel.setPhonenumber(rs.getLong("phone"));
		              //  usermodel.setCreatedAt(rs.getTimestamp("created_at"));
		            
		            }

		        } catch (SQLException e) {
		            e.printStackTrace();
		        }

		        return usermodel;
		    }
		 
	public boolean insertUser(userModel m) {
		boolean rowUpdate = false;
		try {
			con = DBConnection.getConnection();
			PreparedStatement ps=con.prepareStatement(insertData);
			ps.setString(1,m.getFirstname());
			ps.setString(2,m.getLastname());
			ps.setString(3,m.getUsername());
			ps.setString(4,m.getEmail());
			ps.setString(5,m.getPassword());
			ps.setLong(6, m.getPhonenumber());
		    rowUpdate= ps.executeUpdate()>0;
		    System.out.println(rowUpdate);
		   
		}catch(SQLException e) {
			System.out.println(e);
		}
		System.out.println("insert users");
		return rowUpdate;
	}

	//select user by id 
	@Override
	public userModel selectUserById(int userId) {
		try {
			con = DBConnection.getConnection();
	    	PreparedStatement ps=con.prepareStatement(selectUserById);
	    	ps.setInt(1,userId);
	    	ResultSet rs = ps.executeQuery();
	    	while(rs.next()) {
	    		int userId1       = rs.getInt("userId");
	    		String firstname = rs.getString("firstname");
	    	    String lastname  = rs.getString("lastname");
	    	    String username1 = rs.getString("username");
	    		String email     = rs.getString("email");
	    		String password  = rs.getString("password");
	    		long phone       = rs.getLong("phone");
	    		usermodel = new userModel(userId1,firstname,lastname,username1,email,password,phone);
	    	}
			
		}catch(Exception e) {
			
		}
		return usermodel;
	}

	
	
	@Override
	public boolean updateUserById(userModel m) {
		String updateUserByid = "update  userDetails2 SET firstname=?,lastname=?,username=?,email=?,passwords=?,phone=? where userId=?";
		boolean rowUpdate = false;
		try {
			con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(updateUserByid);
			
			ps.setString(1,m.getFirstname());
			ps.setString(2,m.getLastname());
			ps.setString(3,m.getUsername());
			ps.setString(4,m.getEmail());
			ps.setString(5,m.getPassword());
			ps.setLong(6,m.getPhonenumber());
			ps.setInt(7, m.getUserId());
			
			rowUpdate =ps.executeUpdate()>0;

		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return rowUpdate ;
	}
	
	

	@Override
	public boolean deleteUserById(int userId) {
		boolean rowUpdate=false;
		try {
			con =DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(deleteUserByid);
			ps.setInt(1,userId);
			rowUpdate = ps.executeUpdate()>0;

			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return rowUpdate;
	}
	
	
	
}
