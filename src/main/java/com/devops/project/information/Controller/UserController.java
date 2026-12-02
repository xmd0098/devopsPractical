package com.devops.project.information.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devops.project.information.Entity.User;
import com.devops.project.information.Service.UserService;

@RestController
public class UserController {

	@Autowired
	UserService userservice;
	
	@GetMapping(value = "/user/userlist")
	public ResponseEntity<List<User>> getUserList() {
		return ResponseEntity.ok(userservice.getUserList());
		
	}
}
