package com.example.board.crud.controller;

import com.example.board.crud.dto.BoardRequestDto;
import com.example.board.crud.dto.BoardResponseDto;
import com.example.board.crud.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // html 화면을 주게 된다면 @Controller를 쓰지만 @ResetController를 씀으로 프론트와 서로 데이터만 주고 받음
@RequestMapping("/api/board") // 맏애 았는 모든 기능들의 기본 주소를 설정
@RequiredArgsConstructor // final 변수를 보고 spring이 알아서 service 로직을 연결해주도록 지시해줌
public class BoardController {
    private final BoardService boardService; // 불어와야 하는 service를 내부 변수로 불러옴 위에 어노테이션 덕분에 자동으로 연결 됨

    @PostMapping // 요청이 들어오면 이 함수를 실행하라는 뜻 위에서 설정한대로 기본값이 /api/board 임
    public ResponseEntity<BoardResponseDto> create(@RequestBody BoardRequestDto request) { // RepositoryEntity<> 이건 현재 코드의 상태 헤더를 관리해줌
        // @RequestBody로 받는 이유는 프론트엔드가 준 문자열을 통역하기 위함
        BoardResponseDto response = boardService.create(request); // 받은 request를 토대로 글을 작성해줌
        return ResponseEntity.status(HttpStatus.CREATED).body(response); // httpStatus로 만어졌다는 신호를 프론트에게 보내고 body에 만든 글을 반환함
    }

    @GetMapping // 정보를 받아 들여 오기위해 사용함
    public ResponseEntity<List<BoardResponseDto>> findAll() {
        List<BoardResponseDto> response = boardService.findAll(); // 전체 목록을 다 받아와서 리스트에 담음
        return ResponseEntity.ok(response); // 프론트엔트에게 상태 코드와 리스트를 반환
    }

    @GetMapping("/{id}") // /api/board/ 고유 아이디
    public ResponseEntity<BoardResponseDto> findOne(@PathVariable Long id) { // 아이디를 통해 게시물을 찾음
        BoardResponseDto response = boardService.findOneBoard(id); // 서비스에서 받은 id의 값을 찾아서 response에 저장
        return ResponseEntity.ok(response); // 프론트에게 상태 코드와 id로 찾은 게시물을 반환
    }

    @PatchMapping("/{id}") // 데이터를 고칠 떄 사용한다 PATCH 방식으로 들어오는 요청을 처리함
    public ResponseEntity<Long> update(@PathVariable Long id, @RequestBody BoardRequestDto request) { // 주소창의 아이디와 현재 게시물을 가져와 수정함
        return ResponseEntity.ok(
                boardService.update(id, request)
        ); // 프론트에게 현재 상태와 업데이트 된 id와 게시물을 반환
    }

    @DeleteMapping("/{id}") // 데이터를 삭제하기 위해 사용함
    public ResponseEntity<Long> update(@PathVariable Long id) { // 주소창의 id를 게시물을 가져옴
        return ResponseEntity.ok(
                boardService.delete(id)
        ); // 프론트에게 상택값을 보내고 그 id에 게시물을 삭제함
    }

    @GetMapping("/{id}/check/{inputPassword}")
    public ResponseEntity<Boolean> checkPassword(@PathVariable Long id, @PathVariable String inputPassword) { // Boolean으로 받는 이유를 id와 비밀번호가 일치하는지만 알려주면 되기 때문이다.
        return ResponseEntity.ok(
                boardService.checkPassword(id, inputPassword)
        ); // id와 비밀번호가 일치한다면 true를 반환해줌
    }
}