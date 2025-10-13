package com.example.swagger_study_demo.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "authors")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "저자 엔티티")
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "저자 ID", example = "1")
    private Long id;

    @Column(nullable = false)
    @Schema(description = "저자명", example = "김개발")
    private String name;

    @Column(unique = true)
    @Schema(description = "이메일", example = "author@example.com")
    private String email;

    @Schema(description = "생년월일", example = "1980-05-15")
    private LocalDate birthDate;

    @Schema(description = "저자 소개", example = "10년 경력의 백엔드 개발자")
    private String bio;

    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
    @Schema(description = "저작 도서 목록")
    private List<Book> books;
}