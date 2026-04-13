package com.myCompany.web.service;
import com.myCompany.web.dto.UserRequestDto;
import com.myCompany.web.dto.UserResponseDto;
import com.myCompany.web.repository.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserMapper userMapper;

    // [회원가입] 이 작업은 Oracle DB(MyBatis) 에서 발생

    @Transactional // 에러가 발생하면 DB를 이전 상태로 롤백
    public UserResponseDto joinUser(UserRequestDto requestDto) {
        // 이메일 중복 검사 (Oracle)
        if (userMapper.existsByEmail(requestDto.getEmail()) > 0) {
            throw new IllegalArgumentException("이미 사용중인 이메일 입니다.");
        }
        // DB에 저장
        userMapper.save(requestDto);

        // 가입 성공 후 정보를 담아 반환
        return new UserResponseDto(
                requestDto.getEmail(),
                null, // 비밀번호는 보안상 리턴하지 않는다.
                requestDto.getPassword(),
                requestDto.getPhoneNumber(),
                requestDto.getAddress()
        );
    }
        // 2. 로그인 로직
        @Transactional(readOnly = true)
        public UserResponseDto loginUser(UserRequestDto userRequestDto) { // UserMapper가 작업을 마치면 Optional<UserResponseDto> 반환!
         // 에러 : @RequestBody는 Controller 전용 어노테이션 서비스는 그저 전달받은 객체를 사용하기만 하면 된다.
            // Optional 기능 : DB에 데이터가 없으면 orElseThrow가 에러 발생시킨다.
            return userMapper.loginUser(userRequestDto.getEmail(), userRequestDto.getPassword())
                    .orElseThrow(() -> new IllegalArgumentException("이메일 또는 비밀번호가 다르다!")); // // Optional 언래핑 : 성공 시 DTO 추출, 실패 시 예외 발생
            // Optional 의 람다식 사용 원래는 복잡한 클래스 사용해야한다. 코드양 감소
    }
}

// SELECT COUNT(*) FROM users WHERE email = #{email} 여기서 COUNT(*)는 숫자를 반환 하므로 JAVA의 매퍼도 int로 받는다
// 이메일이 없으면 → COUNT(*) = 0 → 조건 false → 통과
// 이메일이 있으면 → COUNT(*) = 1 이상 → 조건 true → 중복 처리

// TODO 두개의 서비스를 운용할 것인가? 판단