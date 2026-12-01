package com.lms.service;

import org.springframework.http.ResponseEntity;

import com.lms.dto.LibraryDto;

public interface ILibraryService {

	public ResponseEntity<LibraryDto> saveLibrary(LibraryDto libraryDto,int addressId);
	public ResponseEntity<LibraryDto> findLibraryById(int libraryId);
	public ResponseEntity<LibraryDto> addBookToLibrary(int libraryId,int bookId);
}
