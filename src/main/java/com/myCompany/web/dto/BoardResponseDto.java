package com.myCompany.web.dto;
import com.myCompany.web.entity.BoardEntity;
import lombok.Data; // @Getter, @Setter, @ToString, @EqualsAndHashCoded, @RequiredArgsConstructor와 @Value를 전부 합쳐놓은 어노테이션
import lombok.NoArgsConstructor;

//-------------------------------------------------------------------------------------------------------------
// 서버 -> 프론트 응답 DTO ,Board 응답용 DTO
// 프론트엔드가 원하는 이름표로 세팅
// 서버에서 반환하는 응답 데이터 유효성 검사 어노테이션을 붙이면 혼선발생
//-------------------------------------------------------------------------------------------------------------
@Data
@NoArgsConstructor // MyBatis가 객체를 생성하기 위해 반드시 필요
public class BoardResponseDto {

	private long id;
	private String title;
	private String content;
	private String nickname; // 리액트를 위해 writer 대신 author
	private String indate; // Date 객체 대신 다루기 쉬운 String
	private String image;


	// Entity를 매개변수로 받아서 DTO 완성하는 생성자
	// 명시한 이유 : 데이터 형변환을 하는 비즈니스로직이 있다. Mapping 작업이 필요 @Data는 대입만 한다.
	// 롬복의 자동 생성자는 데이터가 null이면 그냥 null을 넣는다 null체크 비즈니스 로직을 구현했으므로 명시적 작성
	// JPA용 변환기 : JPA로 DB에서 가져온 Entity를 이 객체(DTO) 에 붙여넣기 위해 직접 만든 생성자
	public BoardResponseDto(BoardEntity entity) {
		this.id = (long) entity.getIdx(); // Lombok이 생성하는 메서드
		this.title = entity.getTitle();
		this.content = entity.getContent();
		this.nickname = entity.getWriter();
		this.image = entity.getImage();

		// 서버에서 반환하는 데이터가 없을 때 null체크
		// 내 DTO는 String 변수이지만 꺼내오는 곳 Entity의 가 String이 아니라서 형변환 필요
		this.indate = (entity.getIndate() != null) ? entity.getIndate().toString() : "";
	}	
}
// DTO 에는 BoardEntity를 받는 명시적 생성자만 있고 매개 변수가 없는 기본 생성자가 없다.
// MyBatis는 DB에서 데이터를 가져와 DTO를 만들때, 먼저 빈 객체(기본 생성자) 를 생성한뒤 Setter나 Reflection으로 값을 채운다.
