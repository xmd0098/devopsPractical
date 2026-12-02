package com.devops.project.information.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.devops.project.information.DAO.UserDao;
import com.devops.project.information.Entity.User;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	UserDao userdao;
	
	@Override
	public List<User> getUserList() {
		return userdao.getUserList();
	}

}
