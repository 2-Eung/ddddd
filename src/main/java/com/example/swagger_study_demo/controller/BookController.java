package com.example.swagger_study_demo.controller;

import com.example.swagger_study_demo.dto.BookCreateRequest;
import com.example.swagger_study_demo.dto.BookResponse;
import com.example.swagger_study_demo.dto.ErrorResponse;
import com.example.swagger_study_demo.entity.Book;
import com.example.swagger_study_demo.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "도서 관리",
        description = "도서 등록, 조회, 수정, 삭제 등 도서 관리 관련 API"
)
@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
@Slf4j
public class BookController {

    private final BookService bookService;

    @Operation(
            summary = "도서 등록",
            description = "새로운 도서를 시스템에 등록합니다. ISBN 중복 검사를 수행합니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "도서 등록 성공",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = BookResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "잘못된 요청 데이터",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "ISBN 중복",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            )
    })
    @PostMapping
    public ResponseEntity<BookResponse> createBook(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "도서 등록 정보",
                    required = true
            )
            @Valid @RequestBody BookCreateRequest request
    ) {
        log.info("도서 생성 API 호출: {}", request.getTitle());
        BookResponse response = bookService.createBook(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(
            summary = "도서 상세 조회",
            description = "도서 ID를 통해 특정 도서의 상세 정보를 조회합니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "조회 성공",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = BookResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "도서를 찾을 수 없음",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<BookResponse> getBook(
            @Parameter(
                    description = "조회할 도서의 ID",
                    required = true,
                    example = "1",
                    schema = @Schema(type = "integer", format = "int64")
            )
            @PathVariable Long id
    ) {
        log.info("도서 조회 API 호출: ID={}", id);
        BookResponse response = bookService.getBook(id);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "도서 목록 조회",
            description = "등록된 모든 도서의 목록을 페이징 형태로 조회합니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "조회 성공",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Page.class)
                    )
            )
    })
    @GetMapping
    public ResponseEntity<Page<BookResponse>> getAllBooks(
            @PageableDefault(
                    size = 10,
                    sort = "createdAt",
                    direction = Sort.Direction.DESC
            ) Pageable pageable
    ) {
        log.info("도서 목록 조회 API 호출: 페이지={}", pageable.getPageNumber());
        Page<BookResponse> response = bookService.getAllBooks(pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "도서 검색",
            description = "제목 키워드를 통해 도서를 검색합니다. 대소문자를 구분하지 않습니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "검색 성공",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Page.class)
                    )
            )
    })
    @GetMapping("/search")
    public ResponseEntity<Page<BookResponse>> searchBooks(
            @Parameter(
                    description = "검색할 키워드 (제목에서 검색)",
                    required = true,
                    example = "Spring"
            )
            @RequestParam String keyword,

            @PageableDefault(
                    size = 10,
                    sort = "title",
                    direction = Sort.Direction.ASC
            ) Pageable pageable
    ) {
        log.info("도서 검색 API 호출: 키워드={}", keyword);
        Page<BookResponse> response = bookService.searchBooks(keyword, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "도서 상태 변경",
            description = "도서의 대출 상태를 변경합니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "상태 변경 성공",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = BookResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "도서를 찾을 수 없음",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            )
    })
    @PatchMapping("/{id}/status")
    public ResponseEntity<BookResponse> updateBookStatus(
            @Parameter(
                    description = "상태를 변경할 도서의 ID",
                    required = true,
                    example = "1"
            )
            @PathVariable Long id,

            @Parameter(
                    description = "변경할 도서 상태",
                    required = true,
                    example = "BORROWED",
                    schema = @Schema(
                            type = "string",
                            allowableValues = {"AVAILABLE", "BORROWED", "MAINTENANCE", "OUT_OF_PRINT"}
                    )
            )
            @RequestParam Book.BookStatus status
    ) {
        log.info("도서 상태 변경 API 호출: ID={}, 상태={}", id, status);
        BookResponse response = bookService.updateBookStatus(id, status);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "도서 삭제",
            description = "시스템에서 도서를 완전히 삭제합니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "삭제 성공"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "도서를 찾을 수 없음",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(
            @Parameter(
                    description = "삭제할 도서의 ID",
                    required = true,
                    example = "1"
            )
            @PathVariable Long id
    ) {
        log.info("도서 삭제 API 호출: ID={}", id);
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
}
