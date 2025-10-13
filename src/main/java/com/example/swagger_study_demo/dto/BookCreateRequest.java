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
@Schema(description = "도서 생성 요청 DTO")
public class BookCreateRequest {

    @NotBlank(message = "제목은 필수입니다")
    @Size(max = 200, message = "제목은 200자 이하여야 합니다")
    @Schema(
            description = "도서 제목",
            example = "Spring Boot 완벽 가이드",
            maxLength = 200,
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String title;

    @NotBlank(message = "ISBN은 필수입니다")
    @Pattern(regexp = "^978-\\d{10}$", message = "올바른 ISBN 형식이어야 합니다")
    @Schema(
            description = "ISBN (978-xxxxxxxxxx 형식)",
            example = "978-1234567890",
            pattern = "^978-\\d{10}$",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String isbn;

    @NotNull(message = "출간일은 필수입니다")
    @PastOrPresent(message = "출간일은 현재 날짜 이전이어야 합니다")
    @Schema(
            description = "출간일",
            example = "2024-01-15",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private LocalDate publishedDate;

    @NotNull(message = "가격은 필수입니다")
    @Min(value = 0, message = "가격은 0 이상이어야 합니다")
    @Max(value = 1000000, message = "가격은 1,000,000원 이하여야 합니다")
    @Schema(
            description = "도서 가격 (원)",
            example = "25000",
            minimum = "0",
            maximum = "1000000",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer price;

    @NotNull(message = "저자 ID는 필수입니다")
    @Positive(message = "저자 ID는 양수여야 합니다")
    @Schema(
            description = "저자 ID",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long authorId;
}
