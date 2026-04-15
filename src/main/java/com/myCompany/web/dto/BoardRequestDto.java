package com.myCompany.web.dto;

import jakarta.validation.constraints.NotEmpty;

/**
 * [클라이언트로부터 전달받은 게시글 작성/수정 요청 DTO]
 * - 게시글 작성 시 클라이언트가 보내는 데이터 구조 정의
 * - @NotEmpty로 필수 값 검증 (유효성 검사)
 */
public record BoardRequestDto(
    @NotEmpty(message = "제목은 필수 입력 값입니다.")  // 제목 필수 검증
    String title,    // 게시글 제목
    
    @NotEmpty(message = "내용은 필수 입력 값입니다.") // 내용 필수 검증
    String content,  // 게시글 내용
    
    @NotEmpty(message = "작성자는 필수 입력 값입니다.") // 작성자 필수 검증
    String nickname  // 작성자 닉네임
) {}
