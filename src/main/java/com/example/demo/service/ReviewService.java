package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Review;
import com.example.demo.repository.ReviewRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;

    // CREATE
    public Review createReview(Review review){
        return reviewRepository.save(review);
    }

    // READ ALL
    public List<Review> getAllReviews(){
        return reviewRepository.findAll();
    }

    // READ BY ID
    public Optional<Review> getReviewById(Long id){
        return reviewRepository.findById(id);
    }

    // UPDATE
    public Review updateReview(Long id, Review reviewDetails){

        Review review = reviewRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Review tidak ditemukan dengan id : " + id));

        review.setUserId(reviewDetails.getUserId());
        review.setProductId(reviewDetails.getProductId());
        review.setRating(reviewDetails.getRating());
        review.setComment(reviewDetails.getComment());

        return reviewRepository.save(review);
    }

    // DELETE
    public void deleteReview(Long id){

        Review review = reviewRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Review tidak ditemukan dengan id : " + id));

        reviewRepository.delete(review);
    }

    // SEARCH PRODUCT
    public List<Review> getByProduct(Long productId){
        return reviewRepository.findByProductId(productId);
    }

    // SEARCH RATING
    public List<Review> getByRating(Integer rating){
        return reviewRepository.findByRating(rating);
    }

}