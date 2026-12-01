package com.lms.service;

import org.springframework.http.ResponseEntity;

import com.lms.dto.UserDto;
import com.lms.entity.User;

public interface IUserService {

	public ResponseEntity<Void> saveUser(UserDto userDto,int addressId);
	public ResponseEntity<User> findUserById(int userId);
}
