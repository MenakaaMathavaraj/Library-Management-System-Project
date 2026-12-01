package com.lms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lms.dto.AddressDto;
import com.lms.entity.Address;
import com.lms.service.IAddressService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/address")
public class AddressController {

	@Autowired
	IAddressService addressService;
	
	@PostMapping
	public ResponseEntity<Void> saveAddress(@Valid @RequestBody AddressDto addressDto) {
		return addressService.saveAddress(addressDto);
	}
	@GetMapping("/addressId/{addressId}")
	public ResponseEntity<Address> findAddressById(@PathVariable int addressId){
		return addressService.findAddressById(addressId);
	}
}
