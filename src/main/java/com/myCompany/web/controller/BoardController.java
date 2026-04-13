package com.myCompany.web.controller;

import java.io.IOException;
import java.util.List;

// 1. 스프링이 JSON 데이터를 BoardRequestDTO 객체로 만든다 @Valid를 발견하고, BoardRequestDto 안에 적힌 규칙(@NotEmpty 등)을 스캔
// 2. 클라이언트에서 사용자가 입력한 데이터 (JSON , 폼데이터) 가 서버로 날아올때 그 데이터를 담는 DTO 에만 담는게 정석이다.
import com.myCompany.web.entity.BoardEntity;
import com.myCompany.web.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
// @GetMapping  HTTP GET 요청을 처리하는 핸들러 메서드를 지정


// @RequestParam HTTP 요청의 쿼리 파라미터 값을 컨트롤러 메서드의 파라미터로 바인딩
import org.springframework.web.multipart.MultipartFile;
import com.myCompany.web.dto.BoardRequestDto;
import com.myCompany.web.dto.BoardResponseDto;
import com.myCompany.web.dto.CommentRequestDto;
import com.myCompany.web.dto.CommentResponseDto;
import com.myCompany.web.service.BoardService;
import lombok.RequiredArgsConstructor; // final 붙은 필드의 생성자 자동 생성

// @RestController = @Controller + @ResponseBody 응답할때 jackson을 호출해서 json으로 변환
@RestController // 웹 요청 처리 및 JSON 응답 자동 생성
@RequestMapping("/posts")
@RequiredArgsConstructor
public class BoardController {

	// final : 불변성 보장
	private final BoardService service;
	private final CommentService commentService;

	// @RequestParam HTTP 요청의 쿼리 파라미터 값을 컨트롤러 메서드의 파라미터로 바인딩 URL의 쿼리 스트링에서 오는 데이터
	// 1. [ 목록 조회 ] Service 호출 -> 유효성 검사 -> DB CRUD -> DTO 리턴
	@GetMapping
	public List<BoardResponseDto> getBoardList(@RequestParam(required = false) String keyword) { // keyword : URL의 쿼리 스트링에서 오는 데이터
		return service.getBoardlist(keyword);
	}

	// @Path Variable — URL 경로 자체에 데이터 포함
	// 2. [ 상세 조회 ] Service 호출 -> 유효성 검사 -> DB CRUD -> DTO 리턴
	@GetMapping("/{idx}") // 리소스 경로에 식별자를 넣어서 동적으로 URL에 정보를 담을 수 있다.
	public BoardResponseDto getBoardDetail(@PathVariable("idx") int idx) { // URL에 숫자 45가 있으면 @PathVariable에 자동으로 매핑해 준다.
		return service.getBoardDetail(idx);


	}
	// DB에서 여러 건의 데이터를 가져오면 하나의 객체가 아닌 여러 객체의 묶음이 필요.
	// 즉 테이블의 행 1개 = Board 객체 1개, 이게 여러 개니까 List로 묶어서 반환하는 겁니다.
	// @PathVariable을 사용하면 리소스 경로에 식별자를 넣어서 동적으로 URL에 정보를 담을 수 있다.

	// [글 작성]
	// @RequestBody 대신 @ModelAttribute 사용 ( 파일 + 문자열 이므로 객체로 받아야 한다. 단일 값 아님)
	@PostMapping // 서버의 상태를 변경해달라는 요청
	public String writeBoard(
			@ModelAttribute BoardRequestDto requestDto, // @ModelAttribute 객체를 들고 나가서 URL에 흩어진 데이터를 한꺼번에 담아온다. DTO를 하나 만들고 값을 여러개 받는다.
			@RequestParam(value = "upload", required = false) MultipartFile file // 받은 upload 파일이 null 이어도 에러를 내지 않고 메서드를 정상 실행 (사진없이 글만 쓰고 싶은 사람)
	) throws IllegalStateException, IOException {

		// DTO가 검사한 데이터를 원본 (Entity) 으로 변환해서 Service에 넘긴다.
		BoardEntity board = requestDto.toEntity(); // 외부용 양식을 내부용 문서로 복사 리액트가 보낸 데이터를 그대로 DB에 넣는건 위험하다. 엔티티 변환
		service.writeProcess(board, file); // 작업지시
		return "success"; // 리액트한테 작업 완료 보고
	} // 나중에 리액트에서 상태 코드에 따라 로직을 나누고 싶을 때는 ResponseEntity.ok("success")를 쓰는 게 표준입니다.
	// 나중에 서비스 단에서 파일 저장할 때 try-catch 로 감싸서 파일 용량이 너무 크다는 에러 메세지를 전달하는 로직 추가


//	@RequestBody Json을 자바 객체로 변환 ( 역직렬화 )
	// [글 수정] 리액트의 api.patch(`/posts/${idx}`, updateData) 와 연결
	@PatchMapping("/{idx}") // 매개변수로 뭐가 올지 모르겠지만 들어오는 값을 idx라는 이름의 변수로 취급한다.
	public String editProcess(@PathVariable("idx") int idx, @Valid @RequestBody BoardRequestDto requestDto) {
		service.editBoard(idx, requestDto);
		return "edited";
	}

	// 백엔드가 프론트엔드에게 보내는 수정작업이 끝났다는 응답 메시지.
	// http 통신은 전화와 같다 리액트가 요청(Request)하면 스프링은 반드시 응답(Request) 해야한다. 리액트는 스프링이 던지는 문자열을 보고 다음 행동을 결정한다.
	// @ParhVariable 데이터 위치 : URL경로
	// 5. [글 삭제] 리액트의 api.delete(`/posts/${idx}`) 와 연결
	@DeleteMapping("/{idx}")
	public String deleteProcess(@PathVariable("idx") int idx) {
		service.deleteBoard(idx);
		return "deleted"; // 문자열 그대로 HTTPBody에 실어서 전달 HTTP 응답으로 변환되어 클라이언트한테 전달
	}

	// 스프링은 몇번 게시물인지 모른다 리액트가 주소창에 10을 넣어서 전달해야한다.
	// 댓글 (Comment) 관련 API 댓글관련 @Entity 만들었다 JPA Repository 여기서 클라이언트에게 보내는 통신코드 만들자
	// 주의 : 위 코드를 넣으려면 BoardController 상단에 private final CommentRepository commentRepository; 를 추가하여 생성자 주입을 받아야 한다.
	// 1. 댓글쓰기 POST 특정 게시글 (BoardIdx) 에 새 댓글을 추가한다.
	@PostMapping("/{boardIdx}/comments") // 번호가 boardIdx인 게시글에 속한 댓글 목록에 새로운 데이터 추가
	public String writeComment(
			@PathVariable("boardIdx") int boardIdx, // 이 댓글이 몇번 게시글에 달리는건지 확인
			@Valid @RequestBody CommentRequestDto dto ) { // @RequestBody 객체로 json을 변환해서 받는다!

			// 비즈니스 로직은 Service가  작업한다.
		commentService.writeComment(boardIdx, dto);
		return "comment_saved";
    }

//	[댓글 조회] 특정 게시글 (boardIdx)에 달린 모든 댓글을 가져온다.
	@GetMapping("/{boardIdx}/comments") // 주소창에 필터링 조건이 박혀있다.
	public List<CommentResponseDto> getComments(@PathVariable("boardIdx") int boardIdx) { // 댓글은 한개가 아니라 여러개일 수 있다. LIST!
		// 비즈니스 로직과 DTO 변환을 모두 Service에게 위임
		return commentService.getComments(boardIdx);
	}

	// [댓글 삭제] 특정 댓글 (commentIdx)를 삭제한다.
	@DeleteMapping("/comments/{commentIdx}") // 리액트가 commentIdx로 보낸게 아니라 스프링이 정해줌
	public String deleteComment(@PathVariable("commentIdx") int commentIdx) {
		// 삭제 Service에게 위임
		commentService.deleteComment(commentIdx);
		return "comment_deleted";
	}
}

// @RequestMapping, @GetMapping, @PostMapping 등의 애노테이션을 사용해 어떤 URL 요청을 어떤 메서드가 처리할지 매핑(라우팅)하는 역할.
// 라우팅: 요청 URL → 메서드 매핑
// 요청 파싱: Path Variable, Query Parameter, Request Body 추출
// 응답 직렬화: 반환값을 JSON 등으로 변환


// @GetMapping에 경로를 생략하면 클래스 레벨의 @RequestMapping 경로를 그대로 상속받는다!
// Spring 어노테이션에서 경로 없이 데이터 받기 @RequestMapping, @GetMapping, @PostMapping 등에서 경로를 생략하면 클래스 레벨의 경로 또는 **기본 경로(/)**로 매핑됩니다.
// @RequestParam(required = false) :: 리액트가 검색어를 보낼수도 있고 안보낼 수도 있다. 필수는 아니다



// 필요한 데이터만 노출 — 민감 정보를 응답에서 제외할 수 있습니다.
// API와 DB의 결합도 감소 — DB 스키마가 바뀌어도 DTO 변환 로직만 수정하면 됩니다.
// 문서화 및 가독성 — DTO 클래스 이름과 필드만 봐도 API 계약을 이해할 수 있습니다.
// 계층 분리 — Controller는 HTTP 통신만, Service는 비즈니스 로직만 담당하게 됩니다.
// Controller가 DTO를 받을때 @Valid 와 @Validated를 사용한다.



// `댓글목록을 가져오는 API가 Comment 엔티티를 통째로 반환 List<Comment> 하고 있다. Comment 안에는 Board가 있고,
// 	Board 안에는 다시 Comment가 엮여있기 때문에, 서버가 다운된다. (무한 재귀 에러)
//	대대그래서 CommentResponseDto를 만들었다! ( 수비수 )


// URL 경로에서 변수값을 추출하여 매개변수 할당 경로변수는 반드시 값을 가져야 하며 값이 없으면 404 에러 발생
// 상세조회, 수정, 삭제 같은 작업에서 리소스 식별자
// 경로 변수는 {id} 값 나타낸다.
// 컨트롤러에서 데이터를 인자에 할당하는 방법 @RequestBody 와 @RequestParam


// @RequestMapping("/posts"): 리액트 통신의 표준 방식인 RESTful API 규격(/posts)을 정확히 따르고 있습니다.
// 완벽한 CRUD 구현: @GetMapping (목록/상세), @PostMapping (글쓰기), @PatchMapping (수정), @DeleteMapping (삭제) 등
// 검색 기능 통합: 과거에는 검색을 따로 분리했었지만, 지금은 getBoardList 메서드 안에서
// @RequestParam(required = false) String keyword를 통해 목록 조회와 검색을 하나의 URL(/posts)로 합쳤다.

// React (프론트) ↔️ DTO (안전한 포장지) ↔️ Controller (백엔드 창구) ↔️ Entity (DB 원본) 프론트 맞춤형
// 포장지 만들기 (BoardResponseDto.java) 먼저 백엔드 프로젝트에 BoardResponseDto 클래스를 하나 만들어줍니다.
// (보통 com.cx.web.dto 패키지를 만들어서 그 안에 넣으면 깔끔합니다.) 이 클래스의 핵심은 "프론트엔드가 쓰기 편하게 이름표(변수명)와 데이터 형태를 바꿔주는 것"

// 의존성 주입 방식의 통일 : BoardService와 BoardRepository를 주입받는 방식이 혼용되어 있다.

// 리액트에서 요청 : axios.get('/posts?keyword=apple')
// 통신 결과: 브라우저 주소창에 http://localhost:8080/posts?keyword=apple이 입력된 것과 같습니다.
//스프링의 동작: @RequestParam이라는 어노테이션이 URL의 ? 뒤에 붙은 keyword라는 이름을 찾아 그 값(apple)을 자바 변수 String keyword에 쏙 집어넣어 줍니다.