package com.myCompany.web.converter;

import com.myCompany.web.dto.CommentRequestDto;
import com.myCompany.web.dto.CommentResponseDto;
import com.myCompany.web.entity.CommentEntity;

/**
 * [댓글 데이터 변환기]
 * - RequestDto ↔ Entity ↔ ResponseDto 간의 데이터 변환 담당
 * - 클라이언트 데이터와 DB 데이터를 서로 다른 구조로 변환
 */
public class CommentConverter {
    
    /**
     * [RequestDto → Entity 변환]
     * - 클라이언트가 보낸 댓글 데이터를 Entity로 변환
     * - 빌더 패턴 사용 (코드 간결, 가독성 향상)
     * - nickname을 writer로 변경 (필드명 매핑)
     * 
     * @param dto 클라이언트로부터 받은 요청 데이터
     * @return DB에 저장할 Entity 객체
     */
    public static CommentEntity toEntity(CommentRequestDto dto) {
        // 빌더 패턴: 필요한 필드만 설정 가능
        return CommentEntity.builder()
            .writer(dto.nickname())   // 클라이언트의 nickname → DB의 writer로 변경
            .content(dto.content())   // 댓글 내용
            .build();                 // Entity 생성
    }
    
    /**
     * [Entity → ResponseDto 변환]
     * - DB에서 조회한 데이터를 클라이언트 응답용으로 변환
     * - ResponseDto의 from() 메서드를 호출하여 변환
     * 
     * @param entity DB에서 조회한 원본 데이터
     * @return 클라이언트에 반환할 응답 데이터
     */
    public static CommentResponseDto toResponseDto(CommentEntity entity) {
        // ResponseDto의 from() 정적 메서드를 통해 변환
        return CommentResponseDto.from(entity);
    }
}
