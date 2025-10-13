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
public class BookCreateRequest {

    @NotBlank(message = "제목은 필수입니다")
    @Size(max = 200, message = "제목은 200자 이하여야 합니다")
    private String title;

    @NotBlank(message = "ISBN은 필수입니다")
    @Pattern(regexp = "^978-\\d{10}$", message = "올바른 ISBN 형식이어야 합니다")
    private String isbn;

    @NotNull(message = "출간일은 필수입니다")
    @PastOrPresent(message = "출간일은 현재 날짜 이전이어야 합니다")
    private LocalDate publishedDate;

    @NotNull(message = "가격은 필수입니다")
    @Min(value = 0, message = "가격은 0 이상이어야 합니다")
    @Max(value = 1000000, message = "가격은 1,000,000원 이하여야 합니다")
    private Integer price;

    @NotNull(message = "저자 ID는 필수입니다")
    @Positive(message = "저자 ID는 양수여야 합니다")
    private Long authorId;
}
