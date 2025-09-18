package com.book.review.service.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor	
public class BookResponse {
	
	private int id;
	
	private String title;
	
	private String author;
	
	private String publishedDate;

}
