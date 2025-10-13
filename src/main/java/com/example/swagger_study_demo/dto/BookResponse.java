package com.example.swagger_study_demo.dto;

import com.example.swagger_study_demo.entity.Book;
import io.swagger.v3.oas.annotations.media.Schema;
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
@Schema(description = "도서 응답 DTO")
public class BookResponse {

    @Schema(description = "도서 ID", example = "1")
    private Long id;

    @Schema(description = "도서 제목", example = "Spring Boot 완벽 가이드")
    private String title;

    @Schema(description = "ISBN", example = "978-1234567890")
    private String isbn;

    @Schema(description = "출간일", example = "2024-01-15")
    private LocalDate publishedDate;

    @Schema(description = "가격", example = "25000")
    private Integer price;

    @Schema(description = "도서 상태", example = "AVAILABLE")
    private Book.BookStatus status;

    @Schema(description = "저자 정보")
    private AuthorResponse author;

    @Schema(description = "생성일시", example = "2024-01-15T10:30:00")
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
