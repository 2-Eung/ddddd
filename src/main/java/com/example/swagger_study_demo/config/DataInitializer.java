package com.example.swagger_study_demo.config;

import com.example.swagger_study_demo.entity.Author;
import com.example.swagger_study_demo.entity.Book;
import com.example.swagger_study_demo.repository.AuthorRepository;
import com.example.swagger_study_demo.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
@Slf4j
@Profile({"dev", "local"})
public class DataInitializer implements CommandLineRunner {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    @Override
    public void run(String... args) {
        if (authorRepository.count() == 0) {
            initializeData();
        }
    }

    private void initializeData() {
        log.info("테스트 데이터 초기화 시작");

        // 저자 생성
        Author author1 = Author.builder()
                .name("김개발")
                .email("kim.dev@example.com")
                .birthDate(LocalDate.of(1985, 3, 15))
                .bio("10년 경력의 백엔드 개발자. Spring 프레임워크 전문가.")
                .build();

        Author author2 = Author.builder()
                .name("이프론트")
                .email("lee.front@example.com")
                .birthDate(LocalDate.of(1990, 7, 22))
                .bio("풀스택 개발자. React와 Vue.js 전문가.")
                .build();

        authorRepository.save(author1);
        authorRepository.save(author2);

        // 도서 생성
        Book book1 = Book.builder()
                .title("Spring Boot 실전 가이드")
                .isbn("978-1234567890")
                .publishedDate(LocalDate.of(2024, 1, 15))
                .price(35000)
                .author(author1)
                .status(Book.BookStatus.AVAILABLE)
                .build();

        Book book2 = Book.builder()
                .title("React 마스터하기")
                .isbn("978-2345678901")
                .publishedDate(LocalDate.of(2023, 11, 20))
                .price(28000)
                .author(author2)
                .status(Book.BookStatus.AVAILABLE)
                .build();

        Book book3 = Book.builder()
                .title("마이크로서비스 아키텍처")
                .isbn("978-3456789012")
                .publishedDate(LocalDate.of(2023, 8, 10))
                .price(42000)
                .author(author1)
                .status(Book.BookStatus.BORROWED)
                .build();

        bookRepository.save(book1);
        bookRepository.save(book2);
        bookRepository.save(book3);

        log.info("테스트 데이터 초기화 완료: 저자 {} 명, 도서 {} 권",
                authorRepository.count(), bookRepository.count());
    }
}
