package com.lms.service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import com.lms.util.LibraryMapper;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.lms.dto.BookDto;
import com.lms.entity.Book;
import com.lms.entity.User;
import com.lms.exception.BookNotFoundException;
import com.lms.repository.BookRepository;
import com.lms.repository.UserRepository;
import com.lms.service.IBookService;

/*
 * spring boot validation :
 * postman--json obj--controller---java obj---service--repo--db
 * json obj we have to validate
 * 
 * add dependency
 * set of annotations 
 */
@Service
public class BookService implements IBookService{

	@Autowired
	BookRepository bookRepository;
	@Autowired
	UserRepository userRepository;
	@Autowired
	LibraryMapper mapper;

   

	@Override
	public ResponseEntity<BookDto> saveBook(BookDto bookDto)
	{
		Book book = mapper.convertBookDtoToEntity(bookDto);
		bookRepository.save(book);	
		HttpHeaders headers=new HttpHeaders();
		headers.add("info", "Book saved successfully");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(bookDto);
	}

	@Override
	public ResponseEntity<BookDto> findBookById(int bookId) {
		Optional<Book> optionalBook = bookRepository.findById(bookId);
		HttpHeaders headers=new HttpHeaders();
		if(optionalBook.isPresent()) {
			headers.add("info", "Book Found Successfully");
			Book dbBook = optionalBook.get();
			//convert entity to dto
			BookDto bookDto = mapper.convertBookToDto(dbBook);
			return ResponseEntity.status(HttpStatus.OK).headers(headers).body(bookDto);
		}
		else {
			throw new BookNotFoundException("Book for this id not found");
		}
	}

	@Override
	public ResponseEntity<BookDto> findBookByTitle(String title) {
		Optional<Book> optionalBook = bookRepository.findByTitle(title);
		HttpHeaders headers=new HttpHeaders();
		if(optionalBook.isPresent()) {
			headers.add("info", "Book Found Successfully");
			Book dbBook = optionalBook.get();
			//convert entity to dto
			BookDto bookDto = mapper.convertBookToDto(dbBook);
			return ResponseEntity.status(HttpStatus.OK).headers(headers).body(bookDto);
		}
		else {
			throw new BookNotFoundException("Book for this title not found");
		}
	}

	@Override
	public ResponseEntity<BookDto> borrowBook(int bookId, int userId) {
		Optional<Book> optionalBook = bookRepository.findById(bookId);
		Optional<User> optionalUser = userRepository.findById(userId);
		if(optionalBook.isPresent() && optionalUser.isPresent()) {
			Book book = optionalBook.get();
			User user = optionalUser.get();
			int numberOfCopy = book.getNumberOfCopy();
			if(numberOfCopy>0) {
				book.setBorrowTime(LocalDateTime.now());
				book.setNumberOfCopy(numberOfCopy-1);
				//set user
				List<Book> userBookList = user.getBooks();
				if(userBookList==null) {
					userBookList=new ArrayList<>();
				}
				userBookList.add(book);
				
				user.setBooks(userBookList);
				userRepository.save(user);
				
				List<User> bookUserList = book.getUser();
				if(bookUserList==null) {
					bookUserList=new ArrayList<>();
				}
				bookUserList.add(user);
				book.setUser(bookUserList);
				
				bookRepository.save(book);
				HttpHeaders headers=new HttpHeaders();
				headers.add("info", "Book Borrowed By User Successfully");
				BookDto bookDto = mapper.convertBookToDto(book);
				return ResponseEntity.status(HttpStatus.OK).
						headers(headers).body(bookDto);
			}
			else {
				//NoCopiesAvailableException
				return null;
			}
		}
		else {
			//bookNotFoundException
			return null;
		}
	}
}
