이 구조대로 패키지와 파일을 나누시면 실무에서도 통하는 완벽한 멀티 DB 환경이 됩니다.

Java 설정 파일 (config 패키지)

MysqlMyBatisConfig.java: MySQL 전용 (DataSource 포함)

OracleMyBatisConfig.java: Oracle 전용 (DataSource 포함)

매퍼 인터페이스 (mapper 패키지)

mapper/mysql/: MySQL용 인터페이스 파일들

mapper/oracle/: Oracle용 인터페이스 파일들

쿼리 XML (resources/mapper 폴더)

mapper/mysql/: MySQL용 SQL 파일들

mapper/oracle/: Oracle용 SQL 파일들