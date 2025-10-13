package com.example.swagger_study_demo.exception;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String resourceName, Long id) {
        super(String.format("%s ID %d를 찾을 수 없습니다", resourceName, id));
    }
}