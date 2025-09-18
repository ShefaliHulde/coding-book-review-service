package com.book.review.service.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateBookResponse {
	
	private int id;
	
	private String title;
	
	private String author;
	
	private String publishedDate;

}
