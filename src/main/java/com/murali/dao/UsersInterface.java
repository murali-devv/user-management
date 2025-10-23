package com.murali.dao;

import com.murali.model.userModel;

public interface UsersInterface {
    public userModel getUserByEmailAndPassword(String email, String password);
	public boolean insertUser(userModel m);
	public userModel selectUserById(int userId);
	public boolean updateUserById(userModel m);
	public boolean deleteUserById(int userId);
	
}

