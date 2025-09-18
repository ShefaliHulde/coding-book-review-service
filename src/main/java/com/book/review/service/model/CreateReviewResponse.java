package com.book.review.service.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateReviewResponse {
	
	private int id;
	
	private BookResponse book;
	
	private int rating;
	
	private String comment;

}
