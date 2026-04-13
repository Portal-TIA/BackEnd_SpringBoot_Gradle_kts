package com.myCompany.web.service;

import com.myCompany.web.dto.BoardRequestDto;
import com.myCompany.web.dto.BoardResponseDto;
import org.springframework.transaction.annotation.Transactional; // 자동으로 트랜잭션을 시작하고 커밋 또는 문제 발생시 롤백
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service; // Service 레이어
import org.springframework.web.multipart.MultipartFile; // 파일 업로드 다운로드

import com.myCompany.web.entity.BoardEntity;
import com.myCompany.web.repository.jpa.BoardRepository;

import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class BoardService {
	
    private final BoardRepository repository;

    // 1. [글 작성] 파일 업로드
    @Transactional
    public void writeProcess(BoardEntity board, MultipartFile file) throws IllegalStateException, IOException {
// 작업을 하고 끝난다 DTO 리턴할 필요 없다.
        // 1. 첨부 파일이 없는 경우
        if(file == null || file.isEmpty()) {
            board.setImage(null);
        // 2. 첨부 파일이 있는 경우
        } else {
            String originalFileName = file.getOriginalFilename();

            // 저장 경로 지정
            String uploadDir = "C:/upload/";

            // C드라이브에 upload 폴더가 실수로 지워져 있어도 에러가 나지 않도록 자동 생성
            // 결과가 무시되었다  -> boolean 안전장치를 하나 더 마련하는게 어떤가? 제안if(!folder.exists())
            // [ 버그 ]  : 폴더가 없으면 무조건 에러를 내고 정지하는 코드! 수정필요!
            File folder = new File(uploadDir);

            // 폴더가 존재하지 않는데 생성마저 실패했다면 에러 발생
            // 예외처리인데 실패하면 스프링 서버가 다운되는게 아니다 이 작업 HTTP Request만 즉시 취소시킬 뿐이다.
            // 침묵하는 에러를 말하는 에러로 변경 메서드에 @Transactional 붙어있다 RuntimeException를 하는 순간 트랜젝션을 롤백한다.
            if (!folder.exists() && !folder.mkdirs()) {
                throw new RuntimeException("업로드 폴더 생성할 수 없다!" + uploadDir);
            }

            // UUID (고유 아이디)  생성 및 파일명 조합
            String uuid = UUID.randomUUID().toString();
            String savedName = uuid + "_" + originalFileName;

            // 물리적 파일 저장
            File savedFile = new File(uploadDir, savedName);
            file.transferTo(savedFile);

            // 리액트 <img src="..." /> 태그에서 읽기위해  "/upload/"  웹 주소 경로 붙여서 DB 저장.
            board.setImage("/upload/" + savedName);
        }

        // 작성일자 세팅 (DB에 기본값이 안 들어갈 경우를 대비한 안전장치)
        if(board.getIndate() == null) {
            board.setIndate(new Date());
        }
        repository.save(board);
    }

    // 2. [ 목록 조회 & 검색 ]
    @Transactional(readOnly = true)// 데이터 변경 없이 읽기만 한다. 안정성 향상
    public List<BoardResponseDto> getBoardlist(String keyword) {
        List<BoardEntity> board;

            // 공백만 보낸건 아닌지 확인
            if (keyword != null && !keyword.trim().isEmpty()) {
                board = repository.findByTitleContaining(keyword);
            } else {
                board = repository.findAll(); // findAll() - board 테이블의 모든 행 가져온다.
            }

            // 응답시 Entity를 DTO로 변환하여 리턴
            return board.stream()
                    .map(BoardResponseDto::new) // :: 메서드 참조 연산자 메서드/생성자를 값으로 전달 이메서드를 값으로 써라
                    .collect(Collectors.toList());
        }
// 3. [ 상세 조회 ] null 체크 if 문 사용 Optional 클래스 방식이 아님
    @Transactional(readOnly = true)
    public BoardResponseDto getBoardDetail(int idx) {
        // DB 에서 조회 후 없으면 에러 발생 (안전망)
        BoardEntity board = repository.findById(idx);

        // orElseThrow() 대신 if 문으로 직접 null 체크
        if (board == null) {
            throw new IllegalArgumentException("해당 게시글이 존재하지 않습니다. idx: " + idx);
        }
        // DB에서 갓 꺼낸 객체 board를 프론트엔드 에게 보낼 BoardResponseDTO 에 집어넣는 과정 (DTO 변환)
        return new BoardResponseDto(board);
    }
// 4. [ 글 수정 ] null 체크
    @Transactional
    public void editBoard(int idx, BoardRequestDto requestDto) {
        BoardEntity board = repository.findById(idx);

        if (board == null) {
            throw new IllegalArgumentException("해당 게시글이 존재하지 않습니다. idx: " + idx);
        }
        board.setTitle(requestDto.getTitle());
        board.setContent(requestDto.getContent());
    }
// 5. [ 글 삭제 ]
    @Transactional
    public void deleteBoard(int idx) {
    // 1. 대상이 있는지 확인
        BoardEntity board = repository.findById(idx);

        if (board == null) {
            throw new IllegalArgumentException("해당 게시글이 존재하지 않습니다. idx: " + idx);
        }

    // 2. DB에서 삭제
        repository.delete(board);
    }
}
// Service 계층에서 일어나는 일이니 HTTP 요청을 몰라야 한다.

