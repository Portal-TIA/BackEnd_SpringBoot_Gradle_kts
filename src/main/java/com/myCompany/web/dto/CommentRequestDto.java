package com.myCompany.web.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * [클라이언트로부터 받을 댓글 작성 요청 DTO]
 * - 댓글 작성 시 클라이언트가 보내는 데이터 구조 정의
 * - @NotBlank로 필수 값 검증 (공백 제거 후 검사)
 */
public record CommentRequestDto(
    Long boardId,     // 연결된 게시글 번호 (어떤 게시글에 달린 댓글인지)
    
    @NotBlank         // 작성자 필수 검증 (공백 불가)
    String nickname,  // 댓글 작성자
    
    @NotBlank         // 내용 필수 검증 (공백 불가)
    String content    // 댓글 내용
) {}
