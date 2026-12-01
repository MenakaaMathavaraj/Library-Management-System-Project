package com.lms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lms.dto.BookDto;
import com.lms.service.IBookService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/book")
public class BookController {
	@Autowired
	IBookService bookService;

	@PostMapping
	public ResponseEntity<BookDto> saveBook(@Valid @RequestBody BookDto bookDto){
		return bookService.saveBook(bookDto);
	}
	@GetMapping("/bookId/{bookId}")
	public ResponseEntity<BookDto> findBookById(@PathVariable int bookId){
		return bookService.findBookById(bookId);
	}
	@GetMapping("/title/{title}")
	public ResponseEntity<BookDto> findBookByTitle(@PathVariable String title){
		return bookService.findBookByTitle(title);
	}
	@PatchMapping("/bookId/{bookId}/userId/{userId}")
	public ResponseEntity<BookDto> borrowBook(@PathVariable int bookId,
			@PathVariable int userId){
		return bookService.borrowBook(bookId, userId);
	}
	
}