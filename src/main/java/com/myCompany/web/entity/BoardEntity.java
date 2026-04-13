package com.myCompany.web.entity;

import jakarta.persistence.*;
import lombok.Data; // [레거시] 날짜 시간 데이터 전달용 및 JPA 매핑용 (날짜 저장) .time [신형]

import java.util.Date;

// JPA가 와 매핑할 테이블


//--------------------------------------------------------------------------------
// DB 테이블 매핑되는 Entity 클래스
//--------------------------------------------------------------------------------
@Entity
@Data
@Table(name="Board")
public class BoardEntity {
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO) 
	private int idx;
	
	@Column(nullable = false)
	private String title;

	@Column(columnDefinition = "TEXT", nullable = false) // 본문은 길어질 수 있으니 TEXT 타입으로 지정
	private String content;
	
	@Column(nullable = false)
	private String writer;

	@Column(nullable = false)
	private Date indate;

	// Lombok 사용 안하고 명시적 작성
	public void setIndate(Date indate) { this.indate = indate; }

	private String image; //이미지 파일 이름 + 확장자
}


