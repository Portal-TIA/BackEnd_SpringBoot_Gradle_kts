package com.myCompany.web.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

//-------------------------------------------------------------------------------
// 기존에는 writer라는 이름으로 작성자를 관리했지만 이제는 이 User 객체가 글을 소유하게 된다.
// 사용자 수가 많아질 걸 대비해 PK(기본키)는 LONG을 쓰는게 자바 표준 권장 사항
// 암호화를 하면 원래 비밀번호 보다 훨씬 긴 문자열이 생성된다 @Column(length = 255) 여유롭게 설정
//-------------------------------------------------------------------------------
@Entity
@Getter @Setter
public class UserEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id; // 유저 고유 번호
	
	// 로그인 아이디 (중복 불가)
	@Column(nullable = false, unique = true) // unique : 중복값 불가 (유일값)
	private String email;
	
	// 비밀번호 (평문으로 저장하면 안된다 스프링 시큐리티 에서 BCrypt 알고리즘으로 암호화 해서 저장해야 한다.)
	@Column(nullable = false)
	private String password;

	// 게시판에 표시될 이름
	@Column(nullable = false)
	private String nickname; // 게시판에 표시될 이름 (기존의 writer 역할) 	
}
//-------------------------------------------------------------------------------
//	한명의 유저가 여러개의 글을 쓸수 있음 (1:N 관계)
//	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
//-------------------------------------------------------------------------------