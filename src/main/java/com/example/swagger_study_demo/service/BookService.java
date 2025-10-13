package com.example.swagger_study_demo.service;

import com.example.swagger_study_demo.dto.BookCreateRequest;
import com.example.swagger_study_demo.dto.BookResponse;
import com.example.swagger_study_demo.entity.Author;
import com.example.swagger_study_demo.entity.Book;
import com.example.swagger_study_demo.exception.ResourceNotFoundException;
import com.example.swagger_study_demo.repository.AuthorRepository;
import com.example.swagger_study_demo.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookResponse createBook(BookCreateRequest request) {
        log.info("도서 생성 요청: {}", request.getTitle());

        Author author = authorRepository.findById(request.getAuthorId())
                .orElseThrow(() -> new ResourceNotFoundException("저자", request.getAuthorId()));

        // ISBN 중복 체크
        if (bookRepository.existsByIsbn(request.getIsbn())) {
            throw new IllegalArgumentException("이미 존재하는 ISBN: " + request.getIsbn());
        }

        Book book = Book.builder()
                .title(request.getTitle())
                .isbn(request.getIsbn())
                .publishedDate(request.getPublishedDate())
                .price(request.getPrice())
                .author(author)
                .status(Book.BookStatus.AVAILABLE)
                .build();

        Book savedBook = bookRepository.save(book);
        log.info("도서 생성 완료: ID={}, 제목={}", savedBook.getId(), savedBook.getTitle());

        return BookResponse.from(savedBook);
    }

    @Transactional(readOnly = true)
    public BookResponse getBook(Long id) {
        log.debug("도서 조회: ID={}", id);

        Book book = bookRepository.findByIdWithAuthor(id)
                .orElseThrow(() -> new ResourceNotFoundException("도서", id));

        return BookResponse.from(book);
    }

    @Transactional(readOnly = true)
    public Page<BookResponse> getAllBooks(Pageable pageable) {
        log.debug("도서 목록 조회: 페이지={}, 크기={}", pageable.getPageNumber(), pageable.getPageSize());

        return bookRepository.findAllWithAuthor(pageable)
                .map(BookResponse::from);
    }

    @Transactional(readOnly = true)
    public Page<BookResponse> searchBooks(String keyword, Pageable pageable) {
        log.debug("도서 검색: 키워드={}, 페이지={}", keyword, pageable.getPageNumber());

        return bookRepository.findByTitleContainingIgnoreCaseWithAuthor(keyword, pageable)
                .map(BookResponse::from);
    }

    public void deleteBook(Long id) {
        log.info("도서 삭제 요청: ID={}", id);

        if (!bookRepository.existsById(id)) {
            throw new ResourceNotFoundException("도서", id);
        }

        bookRepository.deleteById(id);
        log.info("도서 삭제 완료: ID={}", id);
    }

    public BookResponse updateBookStatus(Long id, Book.BookStatus status) {
        log.info("도서 상태 변경: ID={}, 상태={}", id, status);

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("도서", id));

        book.setStatus(status);
        Book updatedBook = bookRepository.save(book);

        log.info("도서 상태 변경 완료: ID={}, 상태={}", id, status);
        return BookResponse.from(updatedBook);
    }
}
