package com.myCompany.web.controller;


import com.myCompany.web.dto.UserRequestDto;
import com.myCompany.web.dto.UserResponseDto;
import com.myCompany.web.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user") // 모든 요청 주소 앞에 '/api/user'을 붙인다.
@CrossOrigin(origins = "http://localhost:3000") // 리액트(포트 3000)의 접근을 허락한다.
@RequiredArgsConstructor
public class UserController { // 회원가입, 회원정보 수정, 회원 탈퇴

    private final UserService userService;

    // 1. [회원가입] 요청 처리 (리액트의 POST /api/user/join)
    @PostMapping("/join")
    public UserResponseDto joinUser(@RequestBody UserRequestDto userRequestDto) {
       return userService.joinUser(userRequestDto);
       // 응답으로 UserRequestDto를 반환하면 비밀번호가 리액트로 넘어간다. 아니면 성공 문자열만 보낸다.
    }
    // 2. [로그인] 요청 처리 (리액트의 POST /api/user/login)
    @PostMapping("/login")
    public UserResponseDto loginUser(@RequestBody UserRequestDto userRequestDto) {
        // Service가 작업하고 리턴한 UserResponse를 직접 리턴한다.
        return userService.loginUser(userRequestDto);
        // RESTAPI : 성공여부는 문자열이 아니라 HTTP 상태코드로 반환한다 스프링은 자동으로 상태코드 200 반환
    }
}
// 서로 다른 계층에서 식별자가 같은 이름의 메서드를 사용하는건 권장되는 방식
