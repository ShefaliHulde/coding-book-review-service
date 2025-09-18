package com.book.review.service.service;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.book.review.service.entity.Book;
import com.book.review.service.entity.Review;
import com.book.review.service.entity.User;
import com.book.review.service.model.BookResponse;
import com.book.review.service.model.CreateBookResponse;
import com.book.review.service.model.CreateReviewRequest;
import com.book.review.service.model.CreateReviewResponse;
import com.book.review.service.model.GetReviewResponse;
import com.book.review.service.repository.ReviewRepository;

@Service
public class ReviewService {
	
	private static final Logger logger = LogManager.getLogger(ReviewService.class);
	private final ReviewRepository reviewRepository;
	
	private final BookService bookService;
	
	private final UserService userService;

	public ReviewService(ReviewRepository reviewRepository, BookService bookService, UserService userService) {
		this.reviewRepository = reviewRepository;
		this.bookService = bookService;
		this.userService = userService;
	}
	
	
	public CreateReviewResponse addReview(CreateReviewRequest reviewRequest, int bookId) {
		logger.info("Adding review for book ID: {}, user ID: {}, rating: {}", bookId, reviewRequest.getUserId(), reviewRequest.getRating());
		CreateBookResponse bookResponse = bookService.getBookById(bookId);
		Book book = new Book();
		BeanUtils.copyProperties(bookResponse, book);
		User user = userService.getUserById(reviewRequest.getUserId());
		Review review = new Review();
		review.setUserId(user);
		review.setBookId(book);
		review.setRating(reviewRequest.getRating());
		review.setComment(reviewRequest.getComment());
		
		review = reviewRepository.save(review);
		logger.info("Review saved successfully with ID: {}", review.getId());
		BookResponse response = new BookResponse();
		BeanUtils.copyProperties(bookResponse, response);
		CreateReviewResponse reviewResponse = new CreateReviewResponse();
		reviewResponse.setId(review.getId());
		reviewResponse.setBook(response);
		reviewResponse.setRating(review.getRating());
		reviewResponse.setComment(review.getComment());
		return reviewResponse;
		
	}
	
	public List<GetReviewResponse> getReviewsByBookId(int pageNumber, int pageSize, int bookId) {
		logger.info("Fetching reviews for book ID: {}, page: {}, size: {}", bookId, pageNumber, pageSize);
		Pageable pageable = PageRequest.of(pageNumber, pageSize);
		Page<Review> reviews = reviewRepository.findByBookId_Id(bookId, pageable);
		List<Review> review = reviews.getContent();
		
		List<GetReviewResponse> response = review.stream().map(userReview->{
			GetReviewResponse reviewResponse = new GetReviewResponse();
			reviewResponse.setId(userReview.getId());
			reviewResponse.setUserName(userReview.getUserId().getUserName());
			reviewResponse.setRating(userReview.getRating());
			reviewResponse.setComment(userReview.getComment());
			return reviewResponse;
		}).toList();
		logger.info("Retrieved {} reviews for book ID: {}", response.size(), bookId);
		return response;
		
	}
	
	

}
