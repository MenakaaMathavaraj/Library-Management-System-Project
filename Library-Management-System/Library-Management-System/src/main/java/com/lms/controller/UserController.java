package com.lms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lms.dto.UserDto;
import com.lms.entity.User;
import com.lms.service.IUserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
/*
 * @Operation : specify what is that api created for
 * @ApiReponses(@ApiResponse) : specify what response that api gives
 */
@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	IUserService userService;
	
	@Operation(operationId = "CreateUser",summary = "Addding User",description = "This rest end point is used to create user along with address")
	@ApiResponses(value={@ApiResponse(responseCode = "201",description = "Creates User and return UserDto")})
	@PostMapping("/addressId/{addressId}")
	public ResponseEntity<Void> saveUser(@Valid @RequestBody UserDto userDto,
			@PathVariable int addressId){
		return userService.saveUser(userDto, addressId);
	}
	
	@Operation(operationId = "FetchUser",summary = "Fetch One User",description = "This rest end point is used to fetch one user based on userid")
	@ApiResponses(value={@ApiResponse(responseCode = "200",description = "fetching User using userid and return User Entity"),
			@ApiResponse(responseCode = "400",description = "user for this id not found")})
	@GetMapping("/userId/{userId}")
	public ResponseEntity<User> findUserById(@PathVariable int userId){
		return userService.findUserById(userId);
	}
}
