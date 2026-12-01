package com.lms.util;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.lms.dto.AddressDto;
import com.lms.dto.BookDto;
import com.lms.dto.LibraryDto;
import com.lms.dto.UserDto;
import com.lms.entity.Address;
import com.lms.entity.Book;
import com.lms.entity.Library;
import com.lms.entity.User;

@Component
public class LibraryMapper {

	@Autowired
	ModelMapper modelMapper;
	//convert addressDto to addressEntity
	public Address convertAddressDtoToEntity(AddressDto addressDto) {
		return modelMapper.map(addressDto, Address.class);
	}
	public Book convertBookDtoToEntity(BookDto bookDto) {
		return modelMapper.map(bookDto, Book.class);
	}
	//convert entity to dto
	public AddressDto convertAddressToDto(Address address) {
		return modelMapper.map(address, AddressDto.class);
	}
	public BookDto convertBookToDto(Book book) {
		return modelMapper.map(book, BookDto.class);
	}
	//do the same for user,book and library
	
	public User convertUserDtoToEntity(UserDto userDto) {
		return modelMapper.map(userDto, User.class);
	}
	public Library convertLibraryDtoToEntity(LibraryDto libraryDto) {
		return modelMapper.map(libraryDto, Library.class);
	}
	public LibraryDto convertLibraryEntityToDto(Library library){
		return modelMapper.map(library, LibraryDto.class);
	}
}
