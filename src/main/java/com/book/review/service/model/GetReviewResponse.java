package com.book.review.service.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class GetReviewResponse {
	
	private int id;

	private String userName;
	
	private int rating;
	
	private String comment;

}
