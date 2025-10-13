package com.example.swagger_study_demo.controller;

import com.example.swagger_study_demo.dto.BookCreateRequest;
import com.example.swagger_study_demo.dto.BookResponse;
import com.example.swagger_study_demo.entity.Book;
import com.example.swagger_study_demo.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
@Slf4j
public class BookController {

    private final BookService bookService;

    @PostMapping
    public ResponseEntity<BookResponse> createBook(@Valid @RequestBody BookCreateRequest request) {
        log.info("도서 생성 API 호출: {}", request.getTitle());
        BookResponse response = bookService.createBook(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponse> getBook(@PathVariable Long id) {
        log.info("도서 조회 API 호출: ID={}", id);
        BookResponse response = bookService.getBook(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<Page<BookResponse>> getAllBooks(
            @PageableDefault(
                    size = 10,
                    sort = "createdAt",
                    direction = Sort.Direction.DESC
            ) Pageable pageable
    ) {
        log.info("도서 목록 조회 API 호출: 페이지={}", pageable.getPageNumber());
        Page<BookResponse> response = bookService.getAllBooks(pageable);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<BookResponse>> searchBooks(
            @RequestParam String keyword,
            @PageableDefault(
                    size = 10,
                    sort = "title",
                    direction = Sort.Direction.ASC
            ) Pageable pageable
    ) {
        log.info("도서 검색 API 호출: 키워드={}", keyword);
        Page<BookResponse> response = bookService.searchBooks(keyword, pageable);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<BookResponse> updateBookStatus(
            @PathVariable Long id,
            @RequestParam Book.BookStatus status
    ) {
        log.info("도서 상태 변경 API 호출: ID={}, 상태={}", id, status);
        BookResponse response = bookService.updateBookStatus(id, status);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        log.info("도서 삭제 API 호출: ID={}", id);
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
}
