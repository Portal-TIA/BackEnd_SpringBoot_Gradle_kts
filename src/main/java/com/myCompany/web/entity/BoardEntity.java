package com.myCompany.web.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime; // 신형
//import java.util.Date; 레거시


/*
*
1. @Data 사용 지양 : JPA 엔티티에 롬복의 @Data를 사용하는건 안티패턴 @ToString, @EqualsAndHashCode 자동 생성하는데 양방향 연관관계가 생겼을때 무한참조 에러 발생위험 @Getter만 열어두거나 @Builder사용 권장
2. 날짜 타입 : time.LocalDateTime 사용 권장
3. 작성자 : 단순 문자열로 되어있다. UserEntity를 만들었으므로 향후 작성자 이름을 직접 저장하기 보다 @ManyToOne 사용하여 UserEntity와 연관관계
* ---------------------------------------------------------------------------------
* 팩토리 메서드 : static 키워드가 붙은 생성전용 메서드 User.create()
* ---------------------------------------------------------------------------------
* - 객체가 만들어지는 순간 반드시 거치는 검증로직 강제 가능
* - 이름있는 생성자
*  빌더 + 팩토리 메서드 사용
*  엔티티 내부에 빌더를 숨기고 팩터리 메서드만 외부에 공개하는 방식
 */
// DB 테이블 매핑되는 Entity 클래스
@Builder // 객체 생성시 안정성
@Entity
@Getter // 데이터 안정성
@Table(name="Board")
@NoArgsConstructor(access = AccessLevel.PROTECTED) // JPA와 Builder을 위한 생성자 설정
@AllArgsConstructor
public class BoardEntity {
	
	@Id // 모든 엔티티는 @id 어노테이션이 꼭 필요하다.
	@GeneratedValue(strategy=GenerationType.IDENTITY) // AUTO 보다는 IDENTITY가 제어 명확, 기본값 생성을 DB에 위임
	private int idx;
	
	@Column(nullable = false)
	private String title;
	@Column(columnDefinition = "TEXT", nullable = false) // 본문은 길어질 수 있으니 TEXT 타입으로 지정
	private String content;
	@Column(nullable = false)
	private String writer;
	@Column(nullable = false, updatable = false) // 등록일은 한번 저장하면 수정 안되게 방어
	private LocalDateTime indate;
	private String image; //이미지 파일 이름 + 확장자

	// 저장 전 자동으로 날짜 세팅
	@PrePersist
	protected void onCreateDate() {
		this.indate = LocalDateTime.now();
	}


	// 팩토리 메서드 : 생성 규칙과 유효성 검사
	public static BoardEntity create(String title, String content, String writer) {

		// 2. 객체가 태어나기 전에 유효성 검사
		// trim() : String::문자열 맨 앞과 맨 뒤의 공백 제거
		// isEmpty() : String::문자열이 비어있는지 확인
		if (title == null || title.trim().isEmpty()) {
			throw new IllegalArgumentException("제목은 필수 입력 항목입니다.");
		}
		if (writer == null || writer.trim().isEmpty()) {
			throw new IllegalArgumentException("작성자는 필수이다.");
		}
		// 3. 유효성 검사 통과 시 객체 생성
		return BoardEntity.builder()
				.title(title)
				.content(content)
				.writer(writer)
				.build();
	}
	// 수정 전용 메서드 (Setter 대신 사용)
	public void updateBoard(String title, String content, String image) {
		this.title = title;
		this.content = content;
		if(image != null) { this.image = image; }
	}
}
