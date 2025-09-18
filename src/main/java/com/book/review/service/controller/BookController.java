package com.book.review.service.controller;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.book.review.service.model.CreateBookRequest;
import com.book.review.service.model.CreateBookResponse;
import com.book.review.service.model.DeleteBookResponse;
import com.book.review.service.service.BookService;

@RestController
@RequestMapping("/api")
public class BookController {

	private static final Logger logger = LogManager.getLogger(BookController.class);
	private final BookService bookService;

	public BookController(BookService bookService) {
		this.bookService = bookService;
	}

	@PostMapping("/books")
	public ResponseEntity<CreateBookResponse> addBook(@RequestBody CreateBookRequest bookRequest) {
		logger.info("POST /api/books - Adding new book: {}", bookRequest.getTitle());
		CreateBookResponse response = bookService.addBook(bookRequest);
		logger.info("POST /api/books - Book added successfully with ID: {}", response.getId());
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	@GetMapping("/books")
	public ResponseEntity<List<CreateBookResponse>> getBooks(
			@RequestParam(value = "pageNumber", defaultValue = "0") int pageNumber,
			@RequestParam(value = "pageSize", defaultValue = "2") int pageSize) {
		logger.info("GET /api/books - Fetching all books");
		List<CreateBookResponse> books = bookService.getBooks(pageNumber, pageSize);
		logger.info("GET /api/books - Returned {} books", books.size());
		return new ResponseEntity<>(books, HttpStatus.OK);	
	}

	@GetMapping("/books/{id}")
	public ResponseEntity<CreateBookResponse> getBookById(@PathVariable("id") int bookId) {
		logger.info("GET /api/books/{} - Fetching book by ID", bookId);
		CreateBookResponse book = bookService.getBookById(bookId);
		logger.info("GET /api/books/{} - Book found: {}", bookId, book.getTitle());
		return new ResponseEntity<>(book, HttpStatus.OK);
	}

	@DeleteMapping("/books/{id}")
	public ResponseEntity<DeleteBookResponse> deleteBook(@PathVariable("id") int bookId) {
		logger.info("DELETE /api/books/{} - Deleting book", bookId);
		DeleteBookResponse response = bookService.deleteBook(bookId);
		logger.info("DELETE /api/books/{} - Book deleted successfully", bookId);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

}
