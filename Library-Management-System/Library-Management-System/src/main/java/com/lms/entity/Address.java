package com.lms.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Address {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE,
	generator = "addressid_generator")
	@SequenceGenerator(name = "addressid_generator",
	initialValue = 201,allocationSize = 1)
	private Integer addressId;
	private int houseNumber;
	private String area;
	private String city;
	private String state;
	private String country;
	private long pinCode;
}
