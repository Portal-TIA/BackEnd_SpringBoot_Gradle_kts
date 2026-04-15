package com.myCompany.web.dto;

/**
 * [클라이언트로부터 받을 사용자 등록 요청 DTO]
 * - 회원가입 시 클라이언트가 보내는 데이터 구조 정의
 * - 비밀번호를 포함하여 DB에 저장
 */
public record UserRequestDto(
    String email,       // 사용자 이메일 (로그인 ID로 사용)
    String password,   // 비밀번호 (BCrypt 등으로 암호화 후 저장)
    String phoneNumber,// 전화번호
    String address,    // 주소
    String nickname    // 닉네임
) {} // 여기서 끝나는게 아니라 추가적인 로직을 넣을 수 있다!
