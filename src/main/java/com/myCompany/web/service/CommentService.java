package com.myCompany.web.service;

import com.myCompany.web.converter.CommentConverter;
import com.myCompany.web.dto.CommentRequestDto;
import com.myCompany.web.dto.CommentResponseDto;
import com.myCompany.web.entity.BoardEntity;
import com.myCompany.web.entity.CommentEntity;
import com.myCompany.web.repository.jpa.BoardRepository;
import com.myCompany.web.repository.jpa.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * [댓글 비즈니스 로직]
 * - 댓글 작성, 조회, 삭제 로직 담당
 * - BoardEntity와 연동하여 게시글에 댓글 연결
 */
@Service
@RequiredArgsConstructor
public class CommentService {
    
    private final BoardRepository boardRepository;
    private final CommentRepository commentRepository;

    /**
     * [댓글 작성]
     * 1. 해당 게시글(boardIdx)이 존재하는지 조회
     * 2. 없으면 예외 발생 (게시글 없음)
     * 3. CommentEntity 빌더 패턴으로 생성 (연관된 Board 설정)
     * 4. DB에 저장
     */
    @Transactional
    public void writeComment(int boardIdx, CommentRequestDto requestDto) {
        // 먼저 해당 게시글이 존재하는지 확인
        BoardEntity board = boardRepository.findById(boardIdx)
            .orElseThrow(() -> new IllegalArgumentException("게시글이 존재하지 않습니다."));

        // 빌더 패턴으로 CommentEntity 생성
        // - writer: 댓글 작성자 (RequestDto의 nickname)
        // - content: 댓글 내용
        // - board: 연관된 게시글 (외래키 설정)
        CommentEntity commentEntity = CommentEntity.builder()
            .writer(requestDto.nickname())
            .content(requestDto.content())
            .board(board)
            .build();

        // Repository를 통해 DB에 저장
        commentRepository.save(commentEntity);
    }

    /**
     * [댓글 목록 조회]
     * 1. 특정 게시글(boardIdx)에 해당하는 모든 댓글 조회
     * 2. Entity 리스트를 ResponseDto 리스트로 변환하여 반환
     * 
     * @Transactional(readOnly = true): 읽기 전용 - 성능 최적화
     */
    @Transactional(readOnly = true)
    public List<CommentResponseDto> getComments(int boardIdx) {
        // 특정 게시글에 달린 모든 댓글 조회
        List<CommentEntity> commentEntities = commentRepository.findByBoardIdx(boardIdx);

        // Entity → ResponseDto 변환하여 반환 (stream 사용)
        return commentEntities.stream()
            .map(CommentConverter::toResponseDto)
            .toList();
    }

    /**
     * [댓글 삭제]
     * 1. 댓글 번호(commentIdx)로 삭제
     * 2. @Transactional이 없으면 삭제 후 커밋되지 않음
     */
    public void deleteComment(int commentIdx) {
        // Repository의 deleteById로 삭제 (DELETE 쿼리 실행)
        commentRepository.deleteById(commentIdx);
    }
}
