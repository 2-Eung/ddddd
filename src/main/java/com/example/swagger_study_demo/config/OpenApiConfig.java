package com.example.swagger_study_demo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info().title("도서 관리 시스템 API").description(
                                        """
                                                도서관 시스템을 위한 REST API 문서입니다.
                                                
                                                                    ## 주요 기능
                                                                    - 도서 등록, 조회, 수정, 삭제
                                                                    - 저자 관리
                                                                    - 도서 검색
                                                                    - 대출 상태 관리
                                                
                                                                    ## 인증
                                                                    현재는 인증이 필요하지 않습니다. (데모 버전)
                                                
                                                                    ## 에러 코드
                                                                    - 400: 잘못된 요청
                                                                    - 404: 리소스를 찾을 수 없음
                                                                    - 409: 중복된 데이터
                                                                    - 500: 서버 내부 오류
                                                """
                                ).version("v1.0.0")
                                .contact(new Contact()
                                        .name("도서관 개발팀")
                                        .email("library-dev@example.com")
                                        .url("https://github.com/library-system")
                                )
                                .license(new License().name("MIT License").url("https://opensource.org/licenses/MIT"))
                ).servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("로컬 개발 서버"),
                        new Server()
                                .url("http://api.library.example.com")
                                .description("운영 서버 (예시)")
                ));
    }

    @Bean
    public GroupedOpenApi bookApi() {
        return GroupedOpenApi.builder()
                .group("books")
                .displayName("도서 관리 API")
                .pathsToMatch("/api/books/**")
                .build();
    }

    @Bean
    public GroupedOpenApi authorApi() {
        return GroupedOpenApi.builder()
                .group("authors")
                .displayName("저자 관리 API")
                .pathsToMatch("/api/authors/**")
                .build();
    }

    @Bean
    public GroupedOpenApi publicApi() {
        return GroupedOpenApi.builder()
                .group("public")
                .displayName("전체 API")
                .pathsToMatch("/api/**")
                .build();
    }
}