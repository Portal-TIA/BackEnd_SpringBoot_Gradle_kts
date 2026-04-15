package com.myCompany.web.converter;

import com.myCompany.web.dto.UserRequestDto;
import com.myCompany.web.dto.UserResponseDto;
import com.myCompany.web.entity.UserEntity;

/**
 * [회원 데이터 변환기]
 * - RequestDto ↔ Entity ↔ ResponseDto 간의 데이터 변환 담당
 * - 클라이언트 데이터와 DB 데이터를 서로 다른 구조로 변환
 */
public class UserConverter {
    
    /**
     * [RequestDto → Entity 변환]
     * - 클라이언트가 보낸 회원가입 데이터를 DB 저장용으로 변환
     * - 필요한 필드만 선택하여 Entity 설정
     * 
     * @param dto 클라이언트로부터 받은 요청 데이터
     * @return DB에 저장할 Entity 객체
     */
    public static UserEntity toEntity(UserRequestDto dto) {
        UserEntity entity = new UserEntity();
        entity.setEmail(dto.email());       // 이메일 설정
        entity.setPassword(dto.password()); // 비밀번호 설정
        entity.setNickname(dto.nickname()); // 닉네임 설정
        // phoneNumber, address는 나중에 별도로 설정 가능
        return entity;
    }
    
    /**
     * [Entity → ResponseDto 변환]
     * - DB에서 조회한 데이터를 클라이언트 응답용으로 변환
     * - password는 null로 설정하여 보안 강화 (응답에 포함 안함)
     * 
     * @param entity DB에서 조회한 원본 데이터
     * @return 클라이언트에 반환할 응답 데이터
     */
    public static UserResponseDto toResponseDto(UserEntity entity) {
        return new UserResponseDto(
            entity.getEmail(),           // 이메일
            null,                        // password는 보안상 null로 설정 (응답에서 제외)
            entity.getPhoneNumber(),    // 전화번호
            entity.getAddress(),        // 주소
            entity.getNickname()        // 닉네임
        );
    }
}
