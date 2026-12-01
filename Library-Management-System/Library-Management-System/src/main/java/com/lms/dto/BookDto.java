package com.lms.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookDto {

	private Integer bookId;
	@NotBlank
	@NotNull
	private String title;
	@NotBlank
	@NotNull
	@Size(min = 3,max = 15)//num of character
	private String author;
	private String category;
	private LocalDateTime borrowTime;
	private LocalDateTime returnTime;
	private int numberOfCopy;
}