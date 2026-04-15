package com.myCompany.web.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * [클라이언트에게 반환하는 사용자 정보 DTO]
 * - DB의 Entity를 클라이언트에 안전한 형태로 제공
 * - password는 @JsonIgnore로 JSON 응답에서 제외 (보안)
 */
public record UserResponseDto(
    String email,           // 사용자 이메일 (로그인 ID)
    @JsonIgnore String password,  // 비밀번호 (보안상 응답에서 제외)
    String phoneNumber,    // 전화번호
    String address,        // 주소
    String nickname        // 닉네임
) {}
