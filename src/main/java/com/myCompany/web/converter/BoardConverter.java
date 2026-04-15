package com.myCompany.web.converter;

import com.myCompany.web.dto.BoardRequestDto;
import com.myCompany.web.dto.BoardResponseDto;
import com.myCompany.web.entity.BoardEntity;

/*
* 1. 보안 및 데이터 캡슐화
* 2. 도메인 로직 보호 : DB구조 (Entity)가 변경되었다고 해서 API규격 (DTO) 까지 변경되면 프론트엔드 코드도 수정해야 한다.
* 3. 책임 분리 : 서비스 로직 안에서 new BoardEntity()를 하고 set을 일일히하면 코드가 지저분해진다. 변환하는 작업만 분리
* 정적 메서드 기반의 유틸리티 클래스 방식
* Converter 표준 인터페이스 존재
* MapStruct (1위) ,스프링 표준 Converter 인터페이스 , ModelMapper와 같은 라이브러리 사용 가능
* 유틸리티 클래스 방식
* 팩토리 매서드 방식 사용
*/


/**
 * [게시글 데이터 변환기]
 * - RequestDto ↔ Entity ↔ ResponseDto 간의 데이터 변환 담당
 * - 클라이언트 데이터와 DB 데이터를 서로 다른 구조로 변환
 */
public class BoardConverter {

    /**
     * [RequestDto → Entity 변환]
     * - 클라이언트가 보낸 데이터를 DB 저장용으로 변환
     * - nickname을 writer로 변경 (필드명 매핑)
     * 
     * @param dto 클라이언트로부터 받은 요청 데이터
     * @return DB에 저장할 Entity 객체
     */
    public static BoardEntity toEntity(BoardRequestDto dto) {
        return BoardEntity.builder() // 롬복이 만든 메서드
                .title(dto.title()) // Dto가 Record 이거나 롬복 Getter일때 .title() 인텔리센스 사용 가능
                .content(dto.content())
                .writer(dto.nickname())
                .build(); // 롬복이 만든 빌더 패턴 완성
                // BoardEntity 클래스에 @Builder 가 붙어있어서 인텔리센스가 읽을 수 있다.
    }
    
    /**
     * [Entity → ResponseDto 변환]
     * - DB에서 조회한 데이터를 클라이언트 응답용으로 변환
     * - ResponseDto의 from() 메서드를 호출하여 변환
     * 
     * @param entity DB에서 조회한 원본 데이터
     * @return 클라이언트에 반환할 응답 데이터
     */
    public static BoardResponseDto toResponseDto(BoardEntity entity) {
        // ResponseDto의 from() 정적 메서드를 통해 변환
        return BoardResponseDto.from(entity);
    }
}
