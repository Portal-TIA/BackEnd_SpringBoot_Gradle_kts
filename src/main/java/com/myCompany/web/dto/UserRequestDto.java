package com.myCompany.web.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



// 프론트 - 서버
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestDto { // 회원가입이나 정보 수정시 리액트에서 보낸 JSON을 빈 객체에 담아올 DTO
    private String email;
    private String password;
    private String phoneNumber;
    private String address;
    private String nickname; // 리액트에서 받을 이름
}
