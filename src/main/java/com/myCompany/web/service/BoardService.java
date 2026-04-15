package com.myCompany.web.service;

import com.myCompany.web.component.FileManager;
import com.myCompany.web.converter.BoardConverter;
import com.myCompany.web.dto.BoardRequestDto;
import com.myCompany.web.dto.BoardResponseDto;
import com.myCompany.web.entity.BoardEntity;
import com.myCompany.web.repository.jpa.BoardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * [게시판 비즈니스 로직]
 * - 게시글 CRUD의 핵심 로직을 담당
 * - Controller의 요청 DB 전달, 결과를 변환하여 반환
 */
@Service
@RequiredArgsConstructor
public class BoardService {

    private final BoardRepository repository;
    private final FileManager fileManager;
    /**
     * [게시글 작성]
     * 1. 파일 업로드 처리 (UUID로 중복 방지)
     * 2. 등록일자가 없으면 현재 시간으로 설정
     * 3. DB에 저장
     * 
     * @Transactional: DB 작업이 하나라도 실패하면 전체 롤백
     */
    // 파일 저장
    @Transactional
    public void FileregisterBoard(BoardRequestDto requestDto, MultipartFile file) throws IOException {

        // 1. 파일 처리는 전담 매니저에게 위임 (결과로 경로만 받음)
        String imagePath = fileManager.uploadFile(file);

        // 2. 엔티티 생성 (빌더패턴)
        BoardEntity board = BoardEntity.builder()
                .title(requestDto.title())
                .content(requestDto.content())
                .writer(requestDto.nickname())
                .image(imagePath)
                .build();

        // 3. DB 저장
        repository.save(board);
        }// 이 로직은 잘못되었다 Service 코드가 뚱뚱해졌다! Converter에 책임을 분산하자
    }

    /**
     * [게시글 목록 조회]
     * 1. keyword가 있으면 제목 검색, 없으면 전체 조회
     * 2. Entity 리스트를 ResponseDto 리스트로 변환하여 반환
     * 
     * @Transactional(readOnly = true): 읽기 전용 - 성능 최적화, 더티 체크 방지
     */
    @Transactional(readOnly = true)
    public List<BoardResponseDto> getBoardlist(String keyword) {
        // keyword가 있으면 제목 포함 검색, 없으면 전체 조회
        List<BoardEntity> board = (keyword != null && !keyword.trim().isEmpty())
            ? repository.findByTitleContaining(keyword)
            : repository.findAll();

        // Entity → ResponseDto 변환하여 반환 (stream 사용)
        return board.stream()
            .map(BoardConverter::toResponseDto)
            .toList();
    }

    /**
     * [게시글 상세 조회]
     * 1. idx로 DB에서 조회
     * 2. 없으면 예외 발생 (게시글 없음)
     * 3. ResponseDto로 변환하여 반환
     */
    @Transactional(readOnly = true)
    public BoardResponseDto getBoardDetail(int idx) {
        // findById: Optional 반환 - 값이 없으면 예외 발생
        BoardEntity board = repository.findById(idx)
            .orElseThrow(() -> new IllegalArgumentException("해당 게시글이 존재하지 않습니다. idx: " + idx));
        return BoardConverter.toResponseDto(board);
    }

    /**
     * [게시글 수정]
     * 1. idx로 기존 게시글 조회
     * 2. 제목과 내용만 변경 (작성자, 날짜는 유지)
     * 3. JPA 더티 체킹으로 자동 업데이트
     */
    @Transactional
    public void editBoard(int idx, BoardRequestDto requestDto) {
        BoardEntity board = repository.findById(idx)
            .orElseThrow(() -> new IllegalArgumentException("해당 게시글이 존재하지 않습니다. idx: " + idx));
        // 변경할 필드만 set - JPA가 변경 감지하여 UPDATE 쿼리 자동 실행
        board.setTitle(requestDto.title());
        board.setContent(requestDto.content());
    }

    /**
     * [게시글 삭제]
     * 1. idx로 기존 게시글 조회
     * 2. Repository의 delete 메서드로 삭제
     */
    @Transactional
    public void deleteBoard(int idx) {
        BoardEntity board = repository.findById(idx)
            .orElseThrow(() -> new IllegalArgumentException("해당 게시글이 존재하지 않습니다. idx: " + idx));
        repository.delete(board);
    }
}
// 1. 파일제어 (C드라이브 폴더 생성) 인프라 책임 안짐
// 2. 파일 경로가 인라인 하드코딩 되어있다.
// 1.1 파일 전담 서비스 분리 FileService 클래스
// 1.