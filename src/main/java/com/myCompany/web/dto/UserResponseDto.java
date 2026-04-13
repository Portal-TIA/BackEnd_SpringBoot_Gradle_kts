package com.myCompany.web.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


// 서버 - 프론트
@Data
@NoArgsConstructor // MyBatis가 결과 객체를 생성할 때 사용
@AllArgsConstructor // 모든 필드를 포함한 생성자
public class UserResponseDto {
    private String email; // 아이디 역할을 하는 이메일

    @JsonIgnore // 리액트로 전달되는 JSON에서 이 필드 제외
    private String password;

    private String phoneNumber;
    private String address;
    private String nickname;
}
// password 필드가 없다 브라우저에 비밀번호 유출되는걸 막는다
// MyBatis의 AS 별칭을 사용했으므로 DB 컬럼명과 리액트 데이터가 일치할 필요는 없다.
// 리액트 코드 -> const loginData = { email: "test@abc.com", pw: "1234" };
// MyBatis가 DB에 넣을때 DTO의 변수명으로 DB 컬럼에 값을 집어넣는다.
// Jackson이나 Mybatis는 데이터를 객체에 넣을때 빈 객체를 만든다 @NoArgsConsructor가 쓰인다.
// 이때 @Data가 만들어준 Setter가 쓰인다.

// TODO :: UserDTO와 UserMapper를 이용해서 회원가입과 로그인을 처리하는 UserService 코드작성