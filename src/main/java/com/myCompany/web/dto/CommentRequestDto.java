package com.myCompany.web.dto;


import jakarta.validation.constraints.NotBlank; // Request 이므로 유효성 검사 필요
import lombok.Data;
import lombok.NoArgsConstructor;


//-------------------------------------------------------------------------------------------------------------
// 게시판 댓글 내용 Content와 작성자 writer 서버로 보낼때 사용할 CommentRequestDto
// JPA가 자동으로 comment 새로운 테이블을 만든다.
// 게시글 번호를 저장하는 board_idx 라는 외래키 기둥과 함께! 
//-------------------------------------------------------------------------------------------------------------


@Data
@NoArgsConstructor // JSON 파싱용 빈 객체 필수
public class CommentRequestDto {

	// 사용자가 몇 번 게시글에 댓글을 달았는지 알아야 DB에 저장할 수 있다.
	private Long boardId;

	@NotBlank
	private String nickname;

	@NotBlank
	private String content;
}