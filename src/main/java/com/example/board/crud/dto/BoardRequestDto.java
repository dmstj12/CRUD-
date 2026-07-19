package com.example.board.crud.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter // 외부 클래스의 변수를 불러오는 어노테이션
@NoArgsConstructor
public class BoardRequestDto {
    private String title;
    private String content;
    private String password;
}
