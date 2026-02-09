package aida.librarylite_api.service;

import aida.librarylite_api.dto.ReviewRequest;
import aida.librarylite_api.model.Review;
import aida.librarylite_api.patterns.ReviewBuilder;
import aida.librarylite_api.repository.ReviewRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository repository;

    public ReviewService(ReviewRepository repository) {
        this.repository = repository;
    }

    public Review create(Long bookId, ReviewRequest req) {
        Review review = ReviewBuilder.builder()
                .bookId(bookId)
                .rating(req.getRating())
                .comment(req.getComment())
                .createdAt(LocalDateTime.now())
                .build();

        return repository.create(review);
    }

    public List<Review> getByBookId(Long bookId) {
        return repository.findByBookId(bookId);
    }
}
