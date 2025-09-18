package com.book.review.service.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.book.review.service.entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer>{
	
	Page<Book> findAll(Pageable pageable); 

}
