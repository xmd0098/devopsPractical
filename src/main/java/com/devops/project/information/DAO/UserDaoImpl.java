package com.devops.project.information.DAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import com.devops.project.information.Entity.User;
import com.devops.project.information.Repository.UserRepository;

@Repository
public class UserDaoImpl implements UserDao {
	
	
	@Autowired
	UserRepository userRepository;
	
	private static final String GET_USER_LIST = """
			select name from user where active = 1;
			""";
	
	@Override
	public List<User> getUserList() {
		List<User> userList = userRepository.findAll();
		return userList;
	}

}
