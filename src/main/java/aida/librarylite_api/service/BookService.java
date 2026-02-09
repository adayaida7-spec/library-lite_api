package aida.librarylite_api.service;

import aida.librarylite_api.dto.BookRequest;
import aida.librarylite_api.dto.BookResponse;
import aida.librarylite_api.exception.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    private final List<BookResponse> books = new ArrayList<>();
    private final AtomicLong idGen = new AtomicLong(1);

    public List<BookResponse> getAll() {
        return books;
    }

    public BookResponse getById(Long id) {
        return books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Book with id=" + id + " not found"));
    }

    public BookResponse create(BookRequest request) {
        BookResponse created = new BookResponse(
                idGen.getAndIncrement(),
                request.getTitle(),
                request.getAuthor(),
                request.getYear()
        );
        books.add(created);
        return created;
    }

    public BookResponse update(Long id, BookRequest request) {
        BookResponse existing = getById(id);
        existing.setTitle(request.getTitle());
        existing.setAuthor(request.getAuthor());
        existing.setYear(request.getYear());
        return existing;
    }

    public void delete(Long id) {
        BookResponse existing = getById(id);
        books.remove(existing);
    }
}