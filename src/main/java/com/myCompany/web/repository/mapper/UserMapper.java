package com.myCompany.web.repository.mapper;

import com.myCompany.web.dto.UserRequestDto;
import com.myCompany.web.dto.UserResponseDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Optional;

@Mapper
public interface UserMapper {

    // 1. 회원가입 : 리액트가 보낸 회원정보 세트를 받아서 DB에 넣음 (입력 위주)
    int save(UserRequestDto userDto);

    // @Param : 매개변수가 2개 이상인 경우 붙여줘라
    // 2. 로그인 ( 아이디와 비밀번호가 일치하는 회원 조회 )
    Optional<UserResponseDto> loginUser(@Param("email") String email, @Param("password") String password);
    // DB에서 조정한 User의 프로필을 리액트에게 돌려줌
    // 파라미터가 2개이므로 @Param을 사용하는 것이 정석

    // 중복 체크
    int existsByEmail(String email);

    // 전체 유저 조회
    List<UserResponseDto> findAll();
}
