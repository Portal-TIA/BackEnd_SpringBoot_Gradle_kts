package com.myCompany.web.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;


//-------------------------------------------------------------
// @Builder 없이 팩토리 메서드만 사용하는 엔티티
//-------------------------------------------------------------
// - 필드 수가 적을때
// - @Setter 있으면 통제권 상실
// - 단순한 엔티티나 DTO
// - 캡슐화 : 필드를 private로 숨기고 메서드로만 소통
// - 무결성 : signup 메서드 내의 검증 로직이 객체 안정성 보장
// - 가독성 : new 대신 signUp 이름 써서 코드 의도 명확ㅂ
//-------------------------------------------------------------


// 기존에는 writer라는 이름으로 작성자를 관리했지만 이제는 이 User 객체가 글을 소유하게 된다.
// 암호화를 하면 원래 비밀번호 보다 훨씬 긴 문자열이 생성된다 @Column(length = 255) 여유롭게 설정
@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED) // JPA 용 빈 생성자 (보호)
public class UserEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false, unique = true)
	private String email;
	@Column(nullable = false)
	private String password;
	@Column(nullable = false)
	private String nickname;

	private String phoneNumber;
	private String address;


	// private 생성자 (외부에서 new 호출 금지)
	private UserEntity(String email, String password, String nickname) {
		this.email = email;
		this.password = password;
		this.nickname = nickname;
	}

	// 반환값 : UserEntity 가지와 똑같은 타입의 새로운 객체를 생성해서 반환
	// 외부에서 쓸때 클래스 이름으로 메서드만 불렀는데, 우리가 원하는 진짜 객체가 만들어졌다!
	// 정적 팩토리 메서드 (의미있는 이름 부여)
	public static UserEntity signUp(String email, String password, String nickname) {
	// 핵심 검증
	if (email == null || !email.contains("@")) throw new IllegalArgumentException("이메일 형식이 틀리다!");
	return new UserEntity(email, password, nickname);
	}

	// 비즈니스 수정 메서드 (Setter 대신 사용)
	public void changeNickname(String newNickname) {
		this.nickname = newNickname;
	}
}
//-------------------------------------------------------------------------------
//	한명의 유저가 여러개의 글을 쓸수 있음 (1:N 관계)
//	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
//	팩토리 메서드 public : 서비스 레이어에서 호출하기위해 private면 Service에서 비즈니스 로직 불가능
//-------------------------------------------------------------------------------