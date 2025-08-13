package com.Service;

import com.Entity.User;

public interface UserService {

	public User Login(String username, String password);

	public boolean registerUser(String username, String password);

}
