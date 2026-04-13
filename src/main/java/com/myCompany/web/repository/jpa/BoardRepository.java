package com.myCompany.web.repository.jpa;

import java.util.List;

import com.myCompany.web.entity.BoardEntity;
import org.springframework.data.jpa.repository.JpaRepository;

// repository 계층 : 데이터베이스 접근 계층 CRUD 주로 사용되는 계층
// extends : 이걸 보고 Spring이 "얘는 내가 관리할 Repository다" 인식
// Spring이 JpaRepository를 extends한 인터페이스를 전부 스캔
// 메서드 이름을 분석 (findById, findByTitle...)
// Proxy 객체(가짜 구현체)를 런타임에 자동 생성
// BoardRepository를 주입받아 쓸 때 실제로는 Spring이 만든 가짜 구현체가 들어옵니다. 인터페이스 뒤에 숨어있어서 코드상에는 보이지 않습니다.
// 코드상에는 선언만 있어 보이지만, 실행 시점엔 이미 구현체가 메모리에 존재합니다.

public interface BoardRepository extends JpaRepository<BoardEntity, Integer> {

	// 여기까지하면 기본 CRUD 메서드 사용 가능하다!
	public BoardEntity findById(int idx); // 메서드 에는 구현부가 없다 Spring JPA가 구현체를 자동 생성한다 실제로는 DB 조회까지 발생한다.
	List<BoardEntity> findByTitleContaining(String keyword); // LIKE %keyword% 쿼리가 자동으로 생성
}


//--------------------------------------------------------------------
// JpaRepository 인터페이스를 상속받은 인터페이스를 만들면 Spring Data JPA가 자동으로 해당 인터페이스의 구현체를 만들어서 Bean으로 등록한다.
// 기본제공 메서드 (CRUD 연산 관련) save(), findbyId(), findAll(), count(), delete()
// Spring Data JPA는 메서드의 이름뿐만 아니라 반환 타입도 자동 처리
// Board 단건 조회. 데이터가 없으면 null 반환. 2건 이상이면 예외 발생.Optional<Board>단건 조회.
// 데이터 유무를 안전하게 체크 가능 (추천).List<Board>다건 조회.
// 데이터가 없으면 빈 리스트([]) 반환 (null 아님).
// Page<Board>페이징 처리된 조회. 전체 페이지 수, 현재 페이지 번호 등을 포함.
//--------------------------------------------------------------------


// 문제점 : Controller 계층에서 Repository 계층의 메서드를 호출하고 있다 스프링 문법상 에러는 안나지만 추후 문제발생 테스트용 코드에서 사용
// 문제점 2 : 트랜잭션 관리가 되지 않는다