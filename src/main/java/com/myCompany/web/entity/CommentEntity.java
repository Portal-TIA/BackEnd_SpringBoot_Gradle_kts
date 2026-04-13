package com.myCompany.web.entity;

import java.util.Date; // 레거시

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType; // Defines strategies for fetching data from the database.
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn; // 나중에 데이터를 조회할 때 JOIN 쿼리가 잘 나갈 수 있도록, 미리 연결 통로(외래키) 만들어두는 설정
import jakarta.persistence.ManyToOne; // 1:N, N:1 관계 설정
import jakarta.persistence.PrePersist; // JPA 엔티티가 처음으로 DB에 저장 (Insert) 되기 전에 특정 로직 자동 실행
import jakarta.persistence.Table;

import lombok.Builder; // 객체 생성시 안전하게 값을 넣기 위한 Builder 패턴 적용 생성자 추가
import lombok.Getter;

// DB 테이블인 엔티티에 @Setter을 열어두면 여기저기서 값을 바꿀수 있다 위험 생성 시점과 명확한 수정 메서드만 열어놔라
import lombok.NoArgsConstructor; // Comment 엔티티에 기본생성자가 없다는 에러 발생 JPA는 DB에서 데이터를 가져와 객체를 만들때 매개변수 없는 생성자를 반드시 만들어야 한다.


@Entity
@Getter
@NoArgsConstructor
// @Setter 삭제 (객체 안정성 확보)
@Table(name = "tbl_comment") 
public class CommentEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idx;
	private String writer;

	@Column(columnDefinition = "TEXT") // 댓글 내용이 길어질 수 있으므로 설정
	private String content; // 대문자로 변수명 작성하면 JSON 변환 하거나 DB 컬럼과 매핑시 오류 발생 위험

	@Column(updatable = false) // 날짜는 수정되지 않도록 설정
	private Date indate;
	
	// 핵심: 이 댓글이 속한 게시글을 가리킨다.
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "board_idx") // DB 테이블에 board_idx (FK 지정)
	private BoardEntity board;
	
	// 저장 전 자동으로 날짜를 설정
	// JPA가 내부적으로 객체를 생성할때 빈 생성자 필요 protected
	@PrePersist
	protected void onCreate() {
		this.indate = new Date();
	}

	// 생성자 추가
	// 필요한 값을 조립해서 한번에 완성하는 방식
	// 아무값도 받지 않는 new Comment()는 외부에서 사용 불가
	@Builder
	public CommentEntity(String writer, String content, BoardEntity board) {
		this.writer = writer;
		this.content = content;
		this.board = board;
	}
}

