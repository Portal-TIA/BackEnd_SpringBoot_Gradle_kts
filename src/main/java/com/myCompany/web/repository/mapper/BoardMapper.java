package com.myCompany.web.repository.mapper;


import com.myCompany.web.dto.BoardResponseDto;
import org.apache.ibatis.annotations.Mapper;



import java.util.List;

@Mapper // MyBatis가 이 인터페이스를 SQL과 연결하도록 인식 의도 정의
public interface BoardMapper {

    // 1. 게시글 전체 조회 (리맥트 게시판 목록용)
    List<BoardResponseDto> findAll();

    // 2. 게시글 상세 조회 (리액트 상세 페이지용)
    BoardResponseDto findById(int idx); // XML에도 표기되어야 한다.
}
