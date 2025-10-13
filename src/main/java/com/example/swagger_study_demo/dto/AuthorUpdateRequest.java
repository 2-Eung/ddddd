package com.example.swagger_study_demo.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthorUpdateRequest {

    @Size(max = 100, message = "저자명은 100자 이하여야 합니다")
    private String name;

    @Email(message = "올바른 이메일 형식이어야 합니다")
    private String email;

    @Past(message = "생년월일은 과거 날짜여야 합니다")
    private LocalDate birthDate;

    @Size(max = 500, message = "저자 소개는 500자 이하여야 합니다")
    private String bio;
}
