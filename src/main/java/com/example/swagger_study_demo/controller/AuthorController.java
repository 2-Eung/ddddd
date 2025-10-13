package com.example.swagger_study_demo.controller;

import com.example.swagger_study_demo.dto.AuthorCreateRequest;
import com.example.swagger_study_demo.dto.AuthorResponse;
import com.example.swagger_study_demo.dto.AuthorUpdateRequest;
import com.example.swagger_study_demo.dto.ErrorResponse;
import com.example.swagger_study_demo.service.AuthorService;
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
        name = "저자 관리",
        description = "저자 등록, 조회, 수정, 삭제 등 저자 관리 관련 API"
)
@RestController
@RequestMapping("/api/authors")
@RequiredArgsConstructor
@Slf4j
public class AuthorController {

    private final AuthorService authorService;

    @Operation(
            summary = "저자 등록",
            description = "새로운 저자를 시스템에 등록합니다. 이메일 중복 검사를 수행합니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "저자 등록 성공",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = AuthorResponse.class)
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
                    description = "이메일 중복",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            )
    })
    @PostMapping
    public ResponseEntity<AuthorResponse> createAuthor(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "저자 등록 정보",
                    required = true
            )
            @Valid @RequestBody AuthorCreateRequest request
    ) {
        log.info("저자 생성 API 호출: {}", request.getName());
        AuthorResponse response = authorService.createAuthor(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(
            summary = "저자 상세 조회",
            description = "저자 ID를 통해 특정 저자의 상세 정보를 조회합니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "조회 성공",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = AuthorResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "저자를 찾을 수 없음",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<AuthorResponse> getAuthor(
            @Parameter(
                    description = "조회할 저자의 ID",
                    required = true,
                    example = "1",
                    schema = @Schema(type = "integer", format = "int64")
            )
            @PathVariable Long id
    ) {
        log.info("저자 조회 API 호출: ID={}", id);
        AuthorResponse response = authorService.getAuthor(id);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "저자 목록 조회",
            description = "등록된 모든 저자의 목록을 페이징 형태로 조회합니다."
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
    public ResponseEntity<Page<AuthorResponse>> getAllAuthors(
            @PageableDefault(
                    size = 10,
                    sort = "name",
                    direction = Sort.Direction.ASC
            ) Pageable pageable
    ) {
        log.info("저자 목록 조회 API 호출: 페이지={}", pageable.getPageNumber());
        Page<AuthorResponse> response = authorService.getAllAuthors(pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "저자 검색",
            description = "이름 키워드를 통해 저자를 검색합니다. 대소문자를 구분하지 않습니다."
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
    public ResponseEntity<Page<AuthorResponse>> searchAuthors(
            @Parameter(
                    description = "검색할 키워드 (이름에서 검색)",
                    required = true,
                    example = "김"
            )
            @RequestParam String keyword,

            @PageableDefault(
                    size = 10,
                    sort = "name",
                    direction = Sort.Direction.ASC
            ) Pageable pageable
    ) {
        log.info("저자 검색 API 호출: 키워드={}", keyword);
        Page<AuthorResponse> response = authorService.searchAuthors(keyword, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "저자 정보 수정",
            description = "저자의 정보를 수정합니다. 수정하려는 필드만 전달하면 됩니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "수정 성공",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = AuthorResponse.class)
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
                    responseCode = "404",
                    description = "저자를 찾을 수 없음",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "이메일 중복",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<AuthorResponse> updateAuthor(
            @Parameter(
                    description = "수정할 저자의 ID",
                    required = true,
                    example = "1"
            )
            @PathVariable Long id,

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "저자 수정 정보",
                    required = true
            )
            @Valid @RequestBody AuthorUpdateRequest request
    ) {
        log.info("저자 정보 수정 API 호출: ID={}", id);
        AuthorResponse response = authorService.updateAuthor(id, request);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "저자 삭제",
            description = "시스템에서 저자를 삭제합니다. 저자에게 연결된 도서가 있으면 삭제할 수 없습니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "삭제 성공"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "저자를 찾을 수 없음",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "저자에게 연결된 도서가 있어 삭제할 수 없음",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAuthor(
            @Parameter(
                    description = "삭제할 저자의 ID",
                    required = true,
                    example = "1"
            )
            @PathVariable Long id
    ) {
        log.info("저자 삭제 API 호출: ID={}", id);
        authorService.deleteAuthor(id);
        return ResponseEntity.noContent().build();
    }
}