package com.example.swagger_study_demo.dto;

import com.example.swagger_study_demo.entity.Book;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookResponse {

    private Long id;
    private String title;
    private String isbn;
    private LocalDate publishedDate;
    private Integer price;
    private Book.BookStatus status;
    private AuthorResponse author;
    private LocalDateTime createdAt;

    public static BookResponse from(Book book) {
        return BookResponse.builder()
                .id(book.getId())
                .title(book.getTitle())
                .isbn(book.getIsbn())
                .publishedDate(book.getPublishedDate())
                .price(book.getPrice())
                .status(book.getStatus())
                .author(book.getAuthor() != null ? AuthorResponse.from(book.getAuthor()) : null)
                .createdAt(book.getCreatedAt())
                .build();
    }
}
