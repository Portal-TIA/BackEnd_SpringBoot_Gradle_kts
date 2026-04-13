-- 데이터베이스 선택
-- MYSQL은 보통 서비스의 주 데이터 저장하는데 많이 사용된다. AUTO_INCREMENT를 사용하는게 특징
USE spring_db;

-- 회원 테이블
CREATE TABLE IF NOT EXISTS member (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '고유 번호'
    user_id     VARCHAR(50) NOT NULL COMMENT '아이디',
    password    VARCHAR(255) NOT NULL COMMENT '비밀번호',
    username    VARCHAR(100) NOT NULL COMMENT '이름',
    email       VARCHAR(150),
    created_at  DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '생성일',
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
-- 테이블 엔진 및 인코딩 옵션 : 테이블을 어떤 방식으로 저장하고 문자를 어떻게 처리할 것인가
-- InnoDB : 가장 표준적이고 강력한 엔진
-- 명시 안하면 기본값 설정 이 테이블에만 설정한다 다른 테이블은 기본값이어도 문제 없다.
-- 데이터베이스를 만들때 기본값을 정해두는게 가능하다.

-- 샘플 데이터 삽입
INSERT INTO member (user_id, password, username, email)
VALUES ('admin', '1234', '관리자','admin@example.com');


