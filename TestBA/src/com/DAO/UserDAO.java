package com.DAO;

import com.Entity.User;

public interface UserDAO {

	public User getUser(String username);

	public boolean userAlreadyExist(String username);

	public void addUser(User user);

}
