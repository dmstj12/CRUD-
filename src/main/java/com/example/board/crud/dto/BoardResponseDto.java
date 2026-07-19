package com.example.board.crud.dto;

import com.example.board.crud.entity.Board;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter // 외부 클래스에서 변수에 접근 가능하게 도와주는 어노테이션
@NoArgsConstructor
public class BoardResponseDto {
    private String title;
    private String content;
    private String password;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public BoardResponseDto(Board board) { // 생성자로 Board클래스의 객체를 받음
        this.title = board.getTitle();
        this.content = board.getContent();
        this.password = board.getPassword();
        this.createdAt = board.getCreatedAt();
        this.updatedAt = board.getUpdatedAt();
    }
}
