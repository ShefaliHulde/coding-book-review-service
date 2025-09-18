package com.book.review.service.service;

import java.time.Instant;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.book.review.service.entity.Book;
import com.book.review.service.exception.ResourceNotFoundException;
import com.book.review.service.model.CreateBookRequest;
import com.book.review.service.model.CreateBookResponse;
import com.book.review.service.model.DeleteBookResponse;
import com.book.review.service.repository.BookRepository;

@Service
public class BookService {
	
	private static final Logger logger = LogManager.getLogger(BookService.class);
	private final BookRepository bookRepository;

	public BookService(BookRepository bookRepository) {
		this.bookRepository = bookRepository;
	}

	public CreateBookResponse addBook(CreateBookRequest bookRequest) {
		logger.info("Adding new book: {}", bookRequest.getTitle());
		Book book = new Book();
		BeanUtils.copyProperties(bookRequest, book);
		logger.debug("Book author: {}", book.getAuthor());
		book = bookRepository.save(book);
		CreateBookResponse bookResponse = new CreateBookResponse();
		BeanUtils.copyProperties(book, bookResponse);
		logger.info("Book added successfully with ID: {}", book.getId());
		return bookResponse;
	}
	
	public List<CreateBookResponse> getBooks(int pageNumber, int pageSize) {
		logger.info("Fetching all books");
		Pageable pageable = PageRequest.of(pageNumber, pageSize);
		Page<Book> pageBooks = bookRepository.findAll(pageable);
		List<Book> books = pageBooks.getContent();
		List<CreateBookResponse> response = books.stream().map(book -> {
			CreateBookResponse bookResponse = new CreateBookResponse();
			BeanUtils.copyProperties(book, bookResponse);
			return bookResponse;
		}).toList();
		logger.info("Retrieved {} books", response.size());
		return response;
	}
	
	public CreateBookResponse getBookById(int bookId) {
		logger.info("Fetching book with ID: {}", bookId);
		Book book = bookRepository.findById(bookId)
			.orElseThrow(() -> {
				logger.error("Book not found with ID: {}", bookId);
				return new ResourceNotFoundException("Book not found with id: " + bookId);
			});
		CreateBookResponse bookResponse = new CreateBookResponse();
		BeanUtils.copyProperties(book, bookResponse);
		logger.info("Book retrieved successfully: {}", book.getTitle());
		return bookResponse;
	}
	
	public DeleteBookResponse deleteBook(int bookId) {
		logger.info("Deleting book with ID: {}", bookId);
		if (!bookRepository.existsById(bookId)) {
			logger.error("Attempted to delete non-existent book with ID: {}", bookId);
			throw new ResourceNotFoundException("Book not found with id: " + bookId);
		}
		bookRepository.deleteById(bookId);
		logger.info("Book deleted successfully with ID: {}", bookId);
		return new DeleteBookResponse("Book Deleted Successfully", Instant.now().toString());
	}
	
	
}
