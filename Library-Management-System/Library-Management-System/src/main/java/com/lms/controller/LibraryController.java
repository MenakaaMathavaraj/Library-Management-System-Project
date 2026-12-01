package com.lms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lms.dto.LibraryDto;
import com.lms.service.ILibraryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/library")
public class LibraryController {

	@Autowired
	ILibraryService libraryService;
	
	@PostMapping("/{addressId}")
	public ResponseEntity<LibraryDto> saveLibrary(@Valid @RequestBody LibraryDto libraryDto,@PathVariable int addressId){
		return libraryService.saveLibrary(libraryDto, addressId);
	}
	@GetMapping("/{libraryId}")
	public ResponseEntity<LibraryDto> findLibraryById(@PathVariable int libraryId){
		return libraryService.findLibraryById(libraryId);
	}
	@PutMapping("/libraryId/{libraryId}/bookId/{bookId}")
	public ResponseEntity<LibraryDto> addBookToLibrary
	(@PathVariable int libraryId,@PathVariable int bookId){
		return libraryService.addBookToLibrary(libraryId, bookId);
	}
}
