package com.example.swagger_study_demo.dto;

import com.example.swagger_study_demo.entity.Author;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthorResponse {

    private Long id;
    private String name;
    private String email;
    private LocalDate birthDate;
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
