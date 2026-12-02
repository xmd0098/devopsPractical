package com.devops.project.information.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devops.project.information.Entity.User;

public interface UserRepository extends JpaRepository<User, Integer>{

}
