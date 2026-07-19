package com.example.board.crud.repository;

import com.example.board.crud.dto.BoardResponseDto;
import com.example.board.crud.entity.Board;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BoardRepository extends JpaRepository<Board, Long> { // 이 Repository가 관리할 entity가 Board이고 Long은 Id를 뜻
    List<BoardResponseDto> findAllByOrderByUpdatedAtDesc();
}