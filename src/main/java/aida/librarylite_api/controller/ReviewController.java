package aida.librarylite_api.controller;

import aida.librarylite_api.dto.ReviewRequest;
import aida.librarylite_api.model.Review;
import aida.librarylite_api.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class ReviewController {

    private final ReviewService service;

    public ReviewController(ReviewService service) {
        this.service = service;
    }


    @PostMapping("/{bookId}/reviews")
    @ResponseStatus(HttpStatus.CREATED)
    public Review addReview(
            @PathVariable Long bookId,
            @Valid @RequestBody ReviewRequest request
    ) {
        return service.create(bookId, request);
    }


    @GetMapping("/{bookId}/reviews")
    public List<Review> getReviews(@PathVariable Long bookId) {
        return service.getByBookId(bookId);
    }
}
