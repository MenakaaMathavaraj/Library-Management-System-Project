package com.lms.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.lms.dto.AddressDto;
import com.lms.entity.Address;
import com.lms.repository.AddressRepository;
import com.lms.service.IAddressService;
import com.lms.util.LibraryMapper;
/*
 * response given should be in form of ResponseEntity object
 * ResponseEntity inbuilt class
 * set message,set HttpStatus Code,set data
 */
@Service
public class AddressService implements IAddressService{

	@Autowired
	LibraryMapper mapper;
	@Autowired
	AddressRepository addressRepository;

	@Override
	public ResponseEntity<Void> saveAddress(AddressDto addressDto) {
		Address address = mapper.convertAddressDtoToEntity(addressDto);
		addressRepository.save(address);
		HttpHeaders headers=new HttpHeaders();
		headers.add("message", "Address Created Successfully");
		return ResponseEntity.status(HttpStatus.CREATED).headers(headers).build();//201
	}
	@Override
	public void updateAddress(AddressDto addressDto) {
		// TODO Auto-generated method stub
	}
	@Override
	public void deleteAddress(int addressId) {
		// TODO Auto-generated method stub
	}
	@Override
	public ResponseEntity<Address> findAddressById(int addressId) {
		Optional<Address> optionalAddress = addressRepository.findById(addressId);
		if(optionalAddress.isPresent()) {
			Address address = optionalAddress.get();
			HttpHeaders headers=new HttpHeaders();
			headers.add("message", "Address For this Id Found Successfully");
			return ResponseEntity.status(HttpStatus.OK).headers(headers).body(address);//200
		}else {
			return null;
		}
	}

	@Override
	public List<Address> findAllAddress() {
		// TODO Auto-generated method stub
		return null;
	}

}
