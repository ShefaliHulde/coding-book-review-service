package com.book.review.service.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.book.review.service.entity.Review;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Integer>{
	
	Page<Review> findByBookId_Id(int bookId, Pageable pageable);

}
