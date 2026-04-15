package com.myCompany.web.service;

import com.myCompany.web.converter.UserConverter;
import com.myCompany.web.dto.UserRequestDto;
import com.myCompany.web.dto.UserResponseDto;
import com.myCompany.web.repository.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * [회원 비즈니스 로직]
 * - 회원가입, 로그인 등 사용자 관련 핵심 로직 담당
 * - MyBatis Mapper를 사용하여 DB 접근 (JPA와 다른 방식)
 */
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserMapper userMapper;

    /**
     * [회원가입]
     * 1. 이메일이 이미 존재하는지 확인
     * 2. 존재하면 예외 발생 (중복 이메일)
     * 3. Mapper를 통해 DB에 저장
     * 4. 저장된 정보를 ResponseDto로 반환
     */
    @Transactional
    public UserResponseDto joinUser(UserRequestDto requestDto) {
        // 이메일 중복 검사 - 0보다 크면 이미 존재하는 이메일
        if (userMapper.existsByEmail(requestDto.email()) > 0) {
            throw new IllegalArgumentException("이미 사용중인 이메일 입니다.");
        }
        // Mapper의 save 메서드로 DB에 INSERT
        userMapper.save(requestDto);

        // 저장 성공 후 클라이언트에 반환할 DTO 생성
        // password는 null로 설정하여 보안 강화 (실제 비밀번호는 DB에 있지만 응답에는 포함 안함)
        return new UserResponseDto(
            requestDto.email(),
            null,
            requestDto.password(),
            requestDto.phoneNumber(),
            requestDto.address()
        );
    }

    /**
     * [로그인]
     * 1. 이메일과 비밀번호로 사용자 조회
     * 2. 없으면 예외 발생 (로그인 실패)
     * 3. 조회된 정보를 ResponseDto로 반환
     * 
     * @Transactional(readOnly = true): 읽기 전용 - 성능 최적화
     */
    @Transactional(readOnly = true)
    public UserResponseDto loginUser(UserRequestDto userRequestDto) {
        // Mapper의 loginUser 메서드로 이메일, 비밀번호 일치 여부 확인
        return userMapper.loginUser(userRequestDto.email(), userRequestDto.password())
            .orElseThrow(() -> new IllegalArgumentException("이메일 또는 비밀번호가 다르다!"));
    }
}
