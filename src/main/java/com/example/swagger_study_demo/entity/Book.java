package com.example.swagger_study_demo.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "books")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "도서 엔티티")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "도서 ID", example = "1")
    private Long id;

    @Column(nullable = false)
    @Schema(description = "도서 제목", example = "Spring Boot 실전 가이드")
    private String title;

    @Column(nullable = false)
    @Schema(description = "ISBN", example = "978-1234567890")
    private String isbn;

    @Schema(description = "출간일", example = "2024-01-15")
    private LocalDate publishedDate;

    @Schema(description = "가격", example = "25000")
    private Integer price;

    @Enumerated(EnumType.STRING)
    @Schema(description = "도서 상태")
    private BookStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id")
    @Schema(description = "저자 정보")
    private Author author;

    @Column(name = "created_at")
    @Schema(description = "생성일시")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (status == null) {
            status = BookStatus.AVAILABLE;
        }
    }

    @Schema(description = "도서 상태")
    public enum BookStatus {
        @Schema(description = "이용 가능")
        AVAILABLE,
        @Schema(description = "대출 중")
        BORROWED,
        @Schema(description = "수리 중")
        MAINTENANCE,
        @Schema(description = "절판")
        OUT_OF_PRINT
    }
}
