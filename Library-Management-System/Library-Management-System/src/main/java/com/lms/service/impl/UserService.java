package com.lms.service.impl;

import java.util.Optional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.lms.dto.UserDto;
import com.lms.entity.Address;
import com.lms.entity.User;
import com.lms.repository.AddressRepository;
import com.lms.repository.UserRepository;
import com.lms.service.IUserService;
import com.lms.util.LibraryMapper;

@Service
public class UserService implements IUserService{

    private final ModelMapper getModelMapper;

	@Autowired
	AddressRepository addressRepository;
	@Autowired
	UserRepository userRepository;
	@Autowired
	LibraryMapper mapper;

    UserService(ModelMapper getModelMapper) {
        this.getModelMapper = getModelMapper;
    }
	
	@Override
	public ResponseEntity<Void> saveUser(UserDto userDto, int addressId) {
		Optional<Address> optionalAddress = addressRepository.findById(addressId);
		if(optionalAddress.isPresent()) {
			Address address = optionalAddress.get();
			//map address to User
			User user = mapper.convertUserDtoToEntity(userDto);
			user.setAddress(address);
			//save user
			userRepository.save(user);
			HttpHeaders headers=new HttpHeaders();
			headers.add("message", "User Created Successfully");
			return ResponseEntity.status(HttpStatus.CREATED).headers(headers).build();//201
		}
		return null;
	}
	@Override
	public ResponseEntity<User> findUserById(int userId) {
		Optional<User> optionalUser = userRepository.findById(userId);
		HttpHeaders headers=new HttpHeaders();
			if(optionalUser.isPresent()) {
			headers.add("info", "User Found Successfully");
			User dbUser = optionalUser.get();
			
			return ResponseEntity.status(HttpStatus.OK).headers(headers).body(dbUser);
		}
		else {
			return null;
		}
	}

}
