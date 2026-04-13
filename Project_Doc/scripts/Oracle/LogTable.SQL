-- 오라클은 데이터 무결성이 중요하거나 대용량 로그를 쌓을때 유리하다. VARCHAR2 와 IDENTITY 문법이 특징

-- 시스템 로그 테이블
-- 오라클은 IF NOT EXISTS 문법이 없으므로 단순 생성하거나 스크립트로 제어
CREATE TABLE system_log (
    log_id     NUMBER GENERATED AS IDENTITY PRIMARY KEY, -- 자동증가 PK
    log_level  VARCHAR(20) NOT NULL,
    message    CLOB        NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP       -- 데이터를 넣는 순간의 시간을 자동으로 찍어라
);
-- TIMESTAMP : 특정 사건이 발생한 정확한 시점 1. 데이터 무결성 (순서 파악) 2. 동시성 제어 3. 검색 및 통계

-- 샘플 데이터 삽입
INSERT INTO system_log (log_level, message)
VALUES ('INFO', '시스템이 성공적 실행 완료');

-- 오라클은 수동 커밋이 필요한 경우가 많다.
COMMIT;
