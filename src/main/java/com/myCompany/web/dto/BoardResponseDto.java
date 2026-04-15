package com.myCompany.web.dto;

import com.myCompany.web.entity.BoardEntity;

/**
 * [클라이언트에게 반환하는 게시글 정보 DTO]
 * - DB의 Entity를 클라이언트에 안전한 형태로 제공
 * - 필드 이름 변경 (writer → nickname), 형식 변환 (Date → String)
 */
public record BoardResponseDto(
    long id,         // DB의 idx를 클라이언트용 id로 변경
    String title,    // 게시글 제목
    String content,  // 게시글 내용
    String nickname, // 작성자 (DB의 writer를 클라이언트에 맞게改名)
    String indate,   // 작성일 (Date형을 String형으로 변환)
    String image     // 이미지 파일명
) {
    /**
     * [Entity → DTO 변환 메서드]
     * 흐름: Controller → Service → Repository에서 가져온 Entity를
     *       클라이언트에게 보내기 전 DTO로 변환
     * 
     * @param entity DB에서 조회한 원본 데이터
     * @return 클라이언트에 반환할 안전한 데이터
     */
    // static 전역접근 : 상태가 없는 공통로직 특정 객체의 데이터가 없어도 입력값만 있으면 수행 가능
       // static 메서드 : 위험하지 않다! 기능만 제공한다면
        // 정적 팩토리 메서드 패턴
    // 1. 이 메서드는 외부의 어떤 변수도 참조하지 않는다. 파라미터로 들어온 entity 라는 재료만 가지고 새로운 BoardResponseDto 객체를 생성하여 반환한다.
    // 상태가 없는 기능이라 static 으로 만들어도 문제되지 않는다.
    public static BoardResponseDto from(BoardEntity entity) {
        return new BoardResponseDto(
            entity.getIdx(),                                  // DB의 기본키 그대로 사용
            entity.getTitle(),                                // 제목 그대로 가져옴
            entity.getContent(),                              // 내용 그대로 가져옴
            entity.getWriter(),                               // DB의 writer → 클라이언트의 nickname으로 변환
            entity.getIndate() != null ? entity.getIndate().toString() : "", // Date → String 변환 (null 안전)
            entity.getImage()                                 // 이미지 파일명 가져옴
        );
    }
}
