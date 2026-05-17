package com.example.b5_ss03_it211.controller;

import com.example.b5_ss03_it211.model.dto.ApiResponse;
import com.example.b5_ss03_it211.model.dto.BookRequest;
import com.example.b5_ss03_it211.model.entity.Book;
import com.example.b5_ss03_it211.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Book>>> getBooks(
            @RequestParam(required = false) String author) {

        if (author != null && !author.isBlank()) {
            List<Book> result = bookService.getBooksByAuthor(author);
            String msg = result.isEmpty()
                    ? "Không tìm thấy sách nào của tác giả '" + author + "'."
                    : "Tìm thấy " + result.size() + " sách của tác giả '" + author + "'.";
            return ResponseEntity.ok(new ApiResponse<>(200, msg, result));
        }

        List<Book> books = bookService.getAllBooks();
        return ResponseEntity.ok(new ApiResponse<>(200, "Lấy danh sách sách thành công.", books));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Book>> getBookById(@PathVariable int id) {
        Optional<Book> book = bookService.getBookById(id);
        if (book.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(404, "Không tìm thấy sách với id = " + id, null));
        }
        return ResponseEntity.ok(new ApiResponse<>(200, "Lấy thông tin sách thành công.", book.get()));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Book>> createBook(@Valid @RequestBody BookRequest request) {
        Book created = bookService.createBook(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(201, "Thêm sách thành công.", created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Book>> updateBook(
            @PathVariable int id,
            @Valid @RequestBody BookRequest request) {

        Optional<Book> updated = bookService.updateBook(id, request);
        if (updated.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(404, "Không tìm thấy sách với id = " + id + " để cập nhật.", null));
        }
        return ResponseEntity.ok(new ApiResponse<>(200, "Cập nhật sách thành công.", updated.get()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteBook(@PathVariable int id) {
        boolean deleted = bookService.deleteBook(id);
        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(404, "Không tìm thấy sách với id = " + id + " để xóa.", null));
        }
        return ResponseEntity.noContent().build();
    }
}
