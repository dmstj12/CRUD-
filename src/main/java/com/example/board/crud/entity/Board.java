package com.example.board.crud.entity;

import com.example.board.crud.dto.BoardRequestDto;
import com.example.board.crud.dto.BoardResponseDto;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity // 이 클래스를 db로 쓰겠다고 지정하는 어노테이션.
@Getter // 외부 클래스에서 private로 선언 되어 있는 값을 불러올 수 있게 도와주는 어노테이션
@Setter // 외부 클래스에서 private로 선언 되어 있는 값을 수정할 수 있게 도와주는 어노테이션
@NoArgsConstructor
@Table(name = "tb_users") // 클래스 이름은 Board지만 db에 tb_users 라는 이름의 테이블로 저장하는 어노테이션
public class Board extends Timestamped{ // Timestamped의 클래스를 상속 받음
    @Id // db에 저장되는 고유 키, 고유 아이디
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 새로운 정보가 추가될 때 마다 id의 값을 1씩 올려줌
    private Long id; // id의 값이 무수히 늘어날 수 있기 때문에 Long으로 선언

    @Column(nullable = false) // 이 변수를 db의 열로 지정하며 null 값으로 둘 수 없음
    private String title; // 변수 선언

    @Column(nullable = false)
    private String content; // 변수 선언

    @Column(nullable = false)
    private String password; // 변수 선언

    public Board(BoardRequestDto request) { // 생성자 BoardRequestDto라는 클래스로 선언된 인스턴스 request에서 title, content, password를 받아서 생성자로 지정
        this.title = request.getTitle();
        this.content = request.getContent();
        this.password = request.getPassword();
    }

    public void update(BoardRequestDto request) { // update 함수 선언 이미 request에 저장되어 있는 변수들의 값을 수정한 값으로 변
        this.title = request.getTitle();
        this.content = request.getContent();
        this.password = request.getPassword();
    }
}
