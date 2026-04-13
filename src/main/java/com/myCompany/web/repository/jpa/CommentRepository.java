package com.myCompany.web.repository.jpa;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.myCompany.web.entity.CommentEntity;


// 댓글 Repository
//  DB에 댓글을 저장하고 꺼내올 CommentRepository 인터페이스
public interface CommentRepository extends JpaRepository<CommentEntity, Integer> {

	// 1번 게시글에 달린 댓글만 가져오는 메서드
	// Board의 idx를 기준으로 댓글 찾는다.
	List<CommentEntity> findByBoardIdx(int boardIdx);
}
