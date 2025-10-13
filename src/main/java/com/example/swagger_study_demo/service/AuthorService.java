package com.example.swagger_study_demo.service;

import com.example.swagger_study_demo.dto.AuthorCreateRequest;
import com.example.swagger_study_demo.dto.AuthorResponse;
import com.example.swagger_study_demo.dto.AuthorUpdateRequest;
import com.example.swagger_study_demo.entity.Author;
import com.example.swagger_study_demo.exception.ResourceNotFoundException;
import com.example.swagger_study_demo.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorResponse createAuthor(AuthorCreateRequest request) {
        log.info("저자 생성 요청: {}", request.getName());

        // 이메일 중복 체크
        if (authorRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("이미 존재하는 이메일: " + request.getEmail());
        }

        Author author = Author.builder()
                .name(request.getName())
                .email(request.getEmail())
                .birthDate(request.getBirthDate())
                .bio(request.getBio())
                .build();

        Author savedAuthor = authorRepository.save(author);
        log.info("저자 생성 완료: ID={}, 이름={}", savedAuthor.getId(), savedAuthor.getName());

        return AuthorResponse.from(savedAuthor);
    }

    @Transactional(readOnly = true)
    public AuthorResponse getAuthor(Long id) {
        log.debug("저자 조회: ID={}", id);

        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("저자", id));

        return AuthorResponse.from(author);
    }

    @Transactional(readOnly = true)
    public Page<AuthorResponse> getAllAuthors(Pageable pageable) {
        log.debug("저자 목록 조회: 페이지={}, 크기={}", pageable.getPageNumber(), pageable.getPageSize());

        return authorRepository.findAll(pageable)
                .map(AuthorResponse::from);
    }

    @Transactional(readOnly = true)
    public Page<AuthorResponse> searchAuthors(String keyword, Pageable pageable) {
        log.debug("저자 검색: 키워드={}, 페이지={}", keyword, pageable.getPageNumber());

        return authorRepository.findByNameContainingIgnoreCase(keyword, pageable)
                .map(AuthorResponse::from);
    }

    public AuthorResponse updateAuthor(Long id, AuthorUpdateRequest request) {
        log.info("저자 정보 수정 요청: ID={}", id);

        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("저자", id));

        // 이메일 변경 시 중복 체크
        if (request.getEmail() != null && !request.getEmail().equals(author.getEmail())) {
            if (authorRepository.existsByEmail(request.getEmail())) {
                throw new IllegalArgumentException("이미 존재하는 이메일: " + request.getEmail());
            }
            author.setEmail(request.getEmail());
        }

        if (request.getName() != null) {
            author.setName(request.getName());
        }
        if (request.getBirthDate() != null) {
            author.setBirthDate(request.getBirthDate());
        }
        if (request.getBio() != null) {
            author.setBio(request.getBio());
        }

        Author updatedAuthor = authorRepository.save(author);
        log.info("저자 정보 수정 완료: ID={}, 이름={}", updatedAuthor.getId(), updatedAuthor.getName());

        return AuthorResponse.from(updatedAuthor);
    }

    public void deleteAuthor(Long id) {
        log.info("저자 삭제 요청: ID={}", id);

        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("저자", id));

        // 저자에 연결된 도서가 있는지 확인
        if (author.getBooks() != null && !author.getBooks().isEmpty()) {
            throw new IllegalStateException("저자에게 연결된 도서가 있어 삭제할 수 없습니다. 도서를 먼저 삭제하세요.");
        }

        authorRepository.deleteById(id);
        log.info("저자 삭제 완료: ID={}", id);
    }
}