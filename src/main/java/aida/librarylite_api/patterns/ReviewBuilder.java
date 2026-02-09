package aida.librarylite_api.patterns;

import aida.librarylite_api.model.Review;

import java.time.LocalDateTime;

public class ReviewBuilder {

    private Long reviewId;
    private Long bookId;
    private Integer rating;
    private String comment;
    private LocalDateTime createdAt;


    public static ReviewBuilder builder() {
        return new ReviewBuilder();
    }

    public ReviewBuilder reviewId(Long reviewId) {
        this.reviewId = reviewId;
        return this;
    }

    public ReviewBuilder bookId(Long bookId) {
        this.bookId = bookId;
        return this;
    }

    public ReviewBuilder rating(Integer rating) {
        this.rating = rating;
        return this;
    }

    public ReviewBuilder comment(String comment) {
        this.comment = comment;
        return this;
    }

    public ReviewBuilder createdAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public Review build() {
        return new Review(
                reviewId,
                bookId,
                rating,
                comment,
                createdAt
        );
    }
}

