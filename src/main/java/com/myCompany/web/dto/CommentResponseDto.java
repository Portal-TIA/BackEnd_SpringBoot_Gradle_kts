package com.myCompany.web.dto;

import com.myCompany.web.entity.CommentEntity;

/**
 * [클라이언트에게 반환하는 댓글 정보 DTO]
 * - DB의 CommentEntity를 클라이언트에 안전한 형태로 제공
 * - 연관된 Board 정보는 idx만 추출하여 반환 (무한 재귀 방지)
 */
public record CommentResponseDto(
    Long idx,          // 댓글 번호 (DB의 idx)
    Long boardId,     // 연결된 게시글 번호 (BoardEntity의 idx만 추출)
    String nickname, // 댓글 작성자 (DB의 writer)
    String content,   // 댓글 내용
    String indate     // 작성일 (Date → String 변환)
) {
    /**
     * [Entity → DTO 변환 메서드]
     * - CommentEntity를 받아 필요한 데이터만 추출하여 DTO로 변환
     * - boardId: 연관된 BoardEntity의 idx만 추출 (null 안전 처리)
     * - indate: Date 객체를 String으로 변환 (null 안전 처리)
     * 
     * @param entity DB에서 조회한 댓글 원본 데이터
     * @return 클라이언트에 반환할 댓글 정보
     */
    public static CommentResponseDto from(CommentEntity entity) {
        return new CommentResponseDto(
            (long) entity.getIdx(),                                              // 댓글 번호
                // 삼항연산자의 반환값이 생성자의 인자로 전달된다.
            entity.getBoard() != null ? (long) entity.getBoard().getIdx() : null, // 연관된 게시글 번호 (null 안전)
            entity.getWriter(),                                                  // 댓글 작성자
            entity.getContent(),                                                // 댓글 내용
            entity.getIndate() != null ? entity.getIndate().toString() : ""      // 작성일 (null 안전)
        );
    }
}
