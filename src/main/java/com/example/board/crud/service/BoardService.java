package com.example.board.crud.service;

import com.example.board.crud.dto.BoardRequestDto;
import com.example.board.crud.dto.BoardResponseDto;
import com.example.board.crud.entity.Board;
import com.example.board.crud.repository.BoardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service // 이 클래스를 서비스용으로 쓰겠다고 알려주는 용도?
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BoardService {
    private final BoardRepository boardRepository;

    @Transactional
    public BoardResponseDto create(BoardRequestDto request) { // create 라는 함수를 만들고 BoardRequestDto로 받는 객체 request를 받음
        Board board = new Board(request); // request 변수를 board 변수에 저장
        boardRepository.save(board); // Repository에 save 저장함
        return new BoardResponseDto(board); // db에 저장된 글을 사용자에게 보여줌
    }

    public List<BoardResponseDto> findAll() { // 리스트에 들어있는 값을 모두 가져와 주는 함숨로 추정
        List<Board> boards = boardRepository.findAll();  // db에 저장 되어 있는 모든 게시글을 다 꺼내옴
        return boards.stream()
                .map(BoardResponseDto::new)
                .collect(Collectors.toList());
    }

    public BoardResponseDto findOneBoard(Long id) { // 게시물이 생성 될 때 주어지는 id를 검색해 찾는 기능
        Board board = boardRepository.findById(id) // repository 에게 주여진 id값을 가진 게시물을 꺼내오라고 함ㅁㅁ
                .orElseThrow(() -> new IllegalArgumentException("조회 실패") // 만약 없다면 조회실패를 내보냄ㅁ
                );
        return new BoardResponseDto(board); // 글이 존재한다면 사용자에게 보여줌
    }

    public Long update(Long id, BoardRequestDto request) { // 수정하고 싶은 게시물의 아이디와 내용을 새로 받음
        Board board = boardRepository.findById(id) // repository 에서 받아온 id의 게시물을 찾음
                .orElseThrow(() -> new IllegalArgumentException("조회 실패")
                );
        board.update(request); // 만들어 놓은 함수 실행
        return board.getId(); // 수정된 게시물의 id를 반환
    }

    @Transactional
    public Long delete(Long id) { // id를 받음
        boardRepository.deleteById(id); // 그 id의 게시물을 삭제
        return id; // 방금 지운 그 글의 id를 반환
    }

    public Boolean checkPassword(Long id, String inputPassword) { // id와 비밀번호를 받음 boolean으로 받는 이유는 맞는지 아닌지만 판별하면 되기 때문이다.
        Board board = boardRepository.findById(id) // 받은 아이디의 정보를 repository에서 찾아 board에 저장
                .orElseThrow(() -> new IllegalArgumentException("조회 실패")
                );
        return board.getPassword().equals(inputPassword); // 만약 저장되여 있던 비밀번호와 받아온 비밀번호가 같댜면 true 반줌
    }
}
