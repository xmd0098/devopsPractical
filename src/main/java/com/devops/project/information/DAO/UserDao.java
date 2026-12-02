package com.devops.project.information.DAO;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.devops.project.information.Entity.User;


public interface UserDao {

	List<User> getUserList();
	
}
