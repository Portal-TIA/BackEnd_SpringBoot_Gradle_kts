package com.myCompany.web.repository.jpa;

import java.util.List; // 조건에 맞는 데이터 모두 가져와라
import java.util.Optional; // ID로 찾았는데 있거나 없거나

import com.myCompany.web.entity.BoardEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BoardRepository extends JpaRepository<BoardEntity, Integer> {

	public Optional<BoardEntity> findById(int idx);
	List<BoardEntity> findByTitleContaining(String keyword);
}
