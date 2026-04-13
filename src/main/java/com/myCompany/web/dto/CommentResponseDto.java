package com.myCompany.web.dto;

// 날짜 시간 데이터 전달용 및 JPA 매핑용 (날짜 저장) 레거시

// java.time
import com.myCompany.web.entity.CommentEntity;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // Getter 있어야 리액트로 JSON 변환이 가능하다.
@NoArgsConstructor // MyBatis 에러 방지용 필수
public class CommentResponseDto {

	private Long email;
	private Long boardId;
	private String nickname;
	private String content;
	private String indate;

	// JPA 용 변환
	public CommentResponseDto(CommentEntity commentEntity) {
		this.email = (long) commentEntity.getIdx();
		this.nickname = commentEntity.getWriter();
		this.content = commentEntity.getContent();
		this.indate = (commentEntity.getIndate() != null) ? commentEntity.getIndate().toString() : "";
		// 외래키 설정에 따라 entity.getBoard().getIdx() 등으로 boardId를 세팅이 가능하다.
	}
}
// 1. MyBatis 에러 방지 기본 생성자가 없다.
// MyBatis는 DB에서 댓글을 가져올때 무조건 빈 객체를 먼저 만들려고 시도한다. 그런데 빈 객체를 만들수 없으니 서버가 다운된다.
// @NoArgsConstructor을 추가해서 MyBatis가 쓸 객체 보장


