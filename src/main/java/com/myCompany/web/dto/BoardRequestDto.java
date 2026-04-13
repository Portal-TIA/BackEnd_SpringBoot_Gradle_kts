package com.myCompany.web.dto;

import com.myCompany.web.entity.BoardEntity;

import jakarta.validation.constraints.NotEmpty; // null 금지, 빈 문자열 금지
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor; // 기본 생성자 자동 생성
import lombok.Setter;


//-------------------------------------------------------------------------------
// 프론트 → 서버 요청 DTO
// 프로젝트가 커질수록 DTO 없이 Entity를 직접 쓰면 나중에 감당 불가
// 요청/응답이 동일하면 하나로 통일 억지로 나누지 않고 같은 구조면 하나의 DTO를 재사용
// DTO의 @NotEmpty는 경고문일 뿐이다 실제 유효한지는 Controller에서 한다.
//-------------------------------------------------------------------------------
@Data // Data 어노테이션은 DTO 에서만 사용한다 Entity 에서는 사용하지 않는다.
@NoArgsConstructor
public class BoardRequestDto {

// @NotNull : null 금지
// @NotEmpty : null 금지, 빈 문자열 금지
// @NotBlank : null 금지, 빈 문자열 금지, 공백문자 금지

	@NotEmpty(message = "제목은 필수 입력 값입니다.")
	private String title;
	@NotEmpty(message = "내용은 필수 입력 값입니다.")
	private String content;
	@NotEmpty(message = "작성자는 필수 입력 값입니다.")
	private String nickname;


	// 프론트에서 받은 DTO 데이터를 JPA DB에 저장하기 위해 Entity로 바꾸는 "변환기" -> Entity
	public BoardEntity toEntity() {
		BoardEntity boardEntity = new BoardEntity();
		boardEntity.setTitle(this.title); // Lombok 생성 메서드.
		boardEntity.setContent(this.content);
		boardEntity.setWriter(this.nickname); // Entity는 writer 이고 DTO는 nickname 일때 여기서 매핑
		return boardEntity;
	}
}