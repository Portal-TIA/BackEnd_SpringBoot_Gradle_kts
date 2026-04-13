package com.myCompany.web.service;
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
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final BoardRepository boardRepository;
    private final CommentRepository commentRepository;

    // 1. [댓글 작성]
    @Transactional
    public void writeComment(int boardIdx, CommentRequestDto requestDto) {
        // 비즈니스 로직과 DB 접근은 여기서 일어난다. //
        BoardEntity board = boardRepository.findById(boardIdx);
        // null 체크 예외 처리 등

        CommentEntity commentEntity = CommentEntity.builder()
                .writer(requestDto.getNickname())
                .content(requestDto.getContent())
                .board(board)
                .build();

        commentRepository.save(commentEntity);
    }
    // 2. [댓글 조회] 컨트롤러 에서 가져온 비즈니스 로직!
    @Transactional(readOnly = true)
    public List<CommentResponseDto> getComments(int boardIdx) {
        // DB에서 댓글 리스트 조회
        List<CommentEntity> commentEntities = commentRepository.findByBoardIdx(boardIdx);

        // 엔티티를 DTO로 변환하여 반환 (무한 재귀 방지)
        return commentEntities.stream()
                .map(CommentResponseDto::new) // :: 이미 존재하는 메서드를 참조로 전달
                .collect(Collectors.toList());
    }
    // 3. [댓글 삭제]
    public void deleteComment(int commentIdx) {
        commentRepository.deleteById(commentIdx);
    }
}
