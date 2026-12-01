package com.lms.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.lms.dto.LibraryDto;
import com.lms.entity.Address;
import com.lms.entity.Book;
import com.lms.entity.Library;
import com.lms.repository.AddressRepository;
import com.lms.repository.BookRepository;
import com.lms.repository.LibraryRepository;
import com.lms.service.ILibraryService;
import com.lms.util.LibraryMapper;

@Service
public class LibraryService implements ILibraryService{
	@Autowired
	AddressRepository addressRepository;
	@Autowired
	LibraryRepository libraryRepository;
	@Autowired
	LibraryMapper mapper;
	@Autowired
	BookRepository bookRepository;

	@Override
	public ResponseEntity<LibraryDto> saveLibrary(LibraryDto libraryDto,int addressId){
		Optional<Address> optionalAddress = addressRepository.findById(addressId);
		Library library = mapper.convertLibraryDtoToEntity(libraryDto);
		if (optionalAddress.isPresent()) {
			Address dbAddress = optionalAddress.get();
			library.setAddress(dbAddress);
			libraryRepository.save(library);

			addressRepository.save(dbAddress);

			return ResponseEntity.status(HttpStatus.CREATED).body(libraryDto);
		}
		else {
			return null;
		}
	}
	@Override
	public ResponseEntity<LibraryDto> findLibraryById(int libraryId)
	{
		Optional<Library> optional = libraryRepository.findById(libraryId);

		if(optional.isPresent()) {
			Library library = optional.get();
			LibraryDto libraryDto = mapper.convertLibraryEntityToDto(library);
			return ResponseEntity.status(HttpStatus.OK).body(libraryDto);
		}
		else {
			return null;
		}
	}
	@Override
	public ResponseEntity<LibraryDto> addBookToLibrary(int libraryId, int bookId) {
		//fetch both object
		Optional<Book> optionalBook = bookRepository.findById(bookId);
		Optional<Library> optionalLibrary = libraryRepository.findById(libraryId);
		if(optionalBook.isPresent() && optionalLibrary.isPresent()) {
			//get entity from optional
			Book book = optionalBook.get();
			Library library = optionalLibrary.get();
			//for library old list of books might be there ,get that
			List<Book> bookList = library.getBooks();
			//if old list is not there ,create new list
			if(bookList==null) {
				bookList=new ArrayList<>();
			}
			//to the list add current book
			bookList.add(book);

			//set the list to library
			library.setBooks(bookList);
			//update library
			libraryRepository.save(library);
			LibraryDto libraryDto = mapper.convertLibraryEntityToDto(library);
			return ResponseEntity.status(HttpStatus.OK).body(libraryDto);
		}
		else {
			return null;
		}
	}
	
}
