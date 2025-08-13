package com.Service;

import com.DAO.UserDAO;
import com.DAO.UserDaoDbImpl;
import com.DAO.UserExcelDaoImpl;
import com.Entity.User;

public class UserServiceIMPL implements UserService {

//	private static UserDAO uda = new UserExcelDaoImpl();
	private static UserDAO uda = new UserDaoDbImpl();

	@Override
	public User Login(String username, String password) {

		User user = uda.getUser(username);

		System.out.println("login user service :- " + user);

		if (user != null && user.getPassword().equals(password)) {
			System.out.println();
			return user;
		}

		return null;
	}

	@Override
	public boolean registerUser(String username, String password) {

		if (uda.userAlreadyExist(username)) {
			return true;
		}

		User user = new User();
		user.setUsername(username);
		user.setPassword(password);
		user.setRole("Customer");

		uda.addUser(user);

		return false;
	}
}
