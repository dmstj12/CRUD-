package com.example.board.crud.entity;

import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Getter // 외부 클래스에서 private로 선언된 변수를 가져오가 위한 어노테이션
@MappedSuperclass // entity로 사용하지는 않지만 db의 열에 같이 저장
@EntityListeners(AuditingEntityListener.class)
public class Timestamped {

    @CreatedDate // 변수가 선언 되었을 때 변수에 컴퓨터 시간을 createAt에 저장
    private LocalDateTime createdAt; // LocalDateTime에 createAt값를 저장

    @LastModifiedDate // 글을 업데이트 했을 때의 시간을 updateAt에 저장
    private LocalDateTime updatedAt; // LocalDateTime에 updateAt값을 저장
}
