package com.lms.service;

import org.springframework.http.ResponseEntity;

import com.lms.dto.BookDto;

public interface IBookService {

	public ResponseEntity<BookDto> saveBook(BookDto bookDto);
	public ResponseEntity<BookDto> findBookById(int bookId) ;
	public ResponseEntity<BookDto> findBookByTitle(String title) ;
	public ResponseEntity<BookDto> borrowBook(int bookId,int userId) ;
	
}
