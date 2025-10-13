package com.example.swagger_study_demo.controller;

import com.example.swagger_study_demo.dto.AuthorCreateRequest;
import com.example.swagger_study_demo.dto.AuthorResponse;
import com.example.swagger_study_demo.dto.AuthorUpdateRequest;
import com.example.swagger_study_demo.service.AuthorService;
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

@RestController
@RequestMapping("/api/authors")
@RequiredArgsConstructor
@Slf4j
public class AuthorController {

    private final AuthorService authorService;

    @PostMapping
    public ResponseEntity<AuthorResponse> createAuthor(@Valid @RequestBody AuthorCreateRequest request) {
        log.info("저자 생성 API 호출: {}", request.getName());
        AuthorResponse response = authorService.createAuthor(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorResponse> getAuthor(@PathVariable Long id) {
        log.info("저자 조회 API 호출: ID={}", id);
        AuthorResponse response = authorService.getAuthor(id);
        return ResponseEntity.ok(response);
    }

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

    @GetMapping("/search")
    public ResponseEntity<Page<AuthorResponse>> searchAuthors(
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

    @PutMapping("/{id}")
    public ResponseEntity<AuthorResponse> updateAuthor(
            @PathVariable Long id,
            @Valid @RequestBody AuthorUpdateRequest request
    ) {
        log.info("저자 정보 수정 API 호출: ID={}", id);
        AuthorResponse response = authorService.updateAuthor(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAuthor(@PathVariable Long id) {
        log.info("저자 삭제 API 호출: ID={}", id);
        authorService.deleteAuthor(id);
        return ResponseEntity.noContent().build();
    }
}
