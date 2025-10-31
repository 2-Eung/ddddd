package com.example.swagger_study_demo.dto;

import com.example.swagger_study_demo.entity.Author;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "저자 응답 DTO")
public class AuthorResponse {

    @Schema(description = "저자 ID", example = "1")
    private Long id;

    @Schema(description = "저자명", example = "김개발")
    private String name;

    @Schema(description = "이메일", example = "author@example.com")
    private String email;

    @Schema(description = "생년월일", example = "1980-05-15")
    private LocalDate birthDate;

    @Schema(description = "저자 소개", example = "10년 경력의 백엔드 개발자")
    private String bio;

    public static AuthorResponse from(Author author) {
        return AuthorResponse.builder()
                .id(author.getId())
                .name(author.getName())
                .email(author.getEmail())
                .birthDate(author.getBirthDate())
                .bio(author.getBio())
                .build();
    }
}