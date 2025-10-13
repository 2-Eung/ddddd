package com.example.swagger_study_demo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "에러 응답 DTO")
public class ErrorResponse {

    @Schema(description = "에러 코드", example = "BOOK_NOT_FOUND")
    private String code;

    @Schema(description = "에러 메시지", example = "해당 ID의 도서를 찾을 수 없습니다")
    private String message;

    @Schema(description = "상세 에러 정보")
    private List<FieldError> fieldErrors;

    @Schema(description = "발생 시간", example = "2024-01-15T10:30:00")
    private LocalDateTime timestamp;

    @Data
    @AllArgsConstructor
    @Schema(description = "필드 에러 정보")
    public static class FieldError {
        @Schema(description = "필드명", example = "title")
        private String field;

        @Schema(description = "에러 메시지", example = "제목은 필수입니다")
        private String message;

        @Schema(description = "입력값", example = "")
        private Object rejectedValue;
    }

    public static ErrorResponse of(String code, String message) {
        return ErrorResponse.builder()
                .code(code)
                .message(message)
                .timestamp(LocalDateTime.now())
                .build();
    }
}

