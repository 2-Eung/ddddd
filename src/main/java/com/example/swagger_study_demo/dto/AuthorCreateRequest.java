package com.example.swagger_study_demo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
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
@Schema(description = "저자 생성 요청 DTO")
public class AuthorCreateRequest {

    @NotBlank(message = "저자명은 필수입니다")
    @Size(max = 100, message = "저자명은 100자 이하여야 합니다")
    @Schema(
            description = "저자명",
            example = "김개발",
            maxLength = 100,
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String name;

    @NotBlank(message = "이메일은 필수입니다")
    @Email(message = "올바른 이메일 형식이어야 합니다")
    @Schema(
            description = "이메일",
            example = "author@example.com",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String email;

    @Past(message = "생년월일은 과거 날짜여야 합니다")
    @Schema(
            description = "생년월일",
            example = "1980-05-15",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED
    )
    private LocalDate birthDate;

    @Size(max = 500, message = "저자 소개는 500자 이하여야 합니다")
    @Schema(
            description = "저자 소개",
            example = "10년 경력의 백엔드 개발자",
            maxLength = 500,
            requiredMode = Schema.RequiredMode.NOT_REQUIRED
    )
    private String bio;
}