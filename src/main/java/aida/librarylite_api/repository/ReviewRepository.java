package aida.librarylite_api.repository;

import aida.librarylite_api.model.Review;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ReviewRepository {

    private final JdbcTemplate jdbcTemplate;

    public ReviewRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Review> rowMapper = (rs, rowNum) -> {
        Review review = new Review();
        review.setReviewId(rs.getLong("review_id"));
        review.setBookId(rs.getLong("book_id"));
        review.setRating(rs.getInt("rating"));
        review.setComment(rs.getString("comment"));
        review.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return review;
    };

    public Review create(Review review) {
        jdbcTemplate.update(
                "INSERT INTO reviews (book_id, rating, comment, created_at) VALUES (?, ?, ?, ?)",
                review.getBookId(),
                review.getRating(),
                review.getComment(),
                review.getCreatedAt()
        );
        return review;
    }

    public List<Review> findByBookId(Long bookId) {
        return jdbcTemplate.query(
                "SELECT * FROM reviews WHERE book_id = ?",
                rowMapper,
                bookId
        );
    }

    public void deleteById(Long reviewId) {
        jdbcTemplate.update(
                "DELETE FROM reviews WHERE review_id = ?",
                reviewId
        );
    }
}
