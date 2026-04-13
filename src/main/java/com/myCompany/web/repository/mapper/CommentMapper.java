package com.myCompany.web.repository.mapper;

import com.myCompany.web.dto.CommentResponseDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper // Mybatis 사용
public interface CommentMapper {

    // 특정 게시글의 댓글 목록 조회 (리액트 상세 페이지 전용)
    List<CommentResponseDto> findByBoardId(Long boardId);
    // boardID : 윗 계층에서 넘겨받은 값 리액트가 10 값으로 요청을 보내면 @GetMapping 설정으로 URL의 10을 자바 변수로 변경
    // Service 계층에서 findByBoardId(boardID)를 호출하여 10 전달


    // 댓글 작성 (리액트에서 입력한 내용 저장)
    void save(CommentResponseDto commentDto);
}
