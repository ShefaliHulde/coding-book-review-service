package com.book.review.service.controller;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.book.review.service.model.CreateReviewRequest;
import com.book.review.service.model.CreateReviewResponse;
import com.book.review.service.model.GetReviewResponse;
import com.book.review.service.service.ReviewService;

@RestController
@RequestMapping("/api")
public class ReviewController {

	private static final Logger logger = LogManager.getLogger(ReviewController.class);
	private final ReviewService reviewService;

	public ReviewController(ReviewService reviewService) {
		this.reviewService = reviewService;
	}

	@PostMapping("/books/{bookId}/reviews")
	public ResponseEntity<CreateReviewResponse> addReview(@RequestBody CreateReviewRequest request,
			@PathVariable("bookId") int bookId) {
		logger.info("POST /api/books/{}/reviews - Adding review for book ID: {}, user ID: {}", bookId, bookId, request.getUserId());
		CreateReviewResponse response = reviewService.addReview(request, bookId);
		logger.info("POST /api/books/{}/reviews - Review added successfully with ID: {}", bookId, response.getId());
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	@GetMapping("/books/{bookId}/reviews")
	public ResponseEntity<List<GetReviewResponse>> getReviewByBookId(@PathVariable("bookId") int bookId,
			@RequestParam(value = "pageNumber", defaultValue = "0") int pageNumber,
			@RequestParam(value = "pageSize", defaultValue = "2") int pageSize) {
		logger.info("GET /api/books/{}/reviews - Fetching reviews for book ID: {}, page: {}, size: {}", bookId, bookId, pageNumber, pageSize);
		List<GetReviewResponse> reviews = reviewService.getReviewsByBookId(pageNumber, pageSize, bookId);
		logger.info("GET /api/books/{}/reviews - Retrieved {} reviews", bookId, reviews.size());
		return new ResponseEntity<>(reviews, HttpStatus.OK);
	}

}
