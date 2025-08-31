package com.kh.homework0829.board.entity;

import com.kh.homework0829.board.dto.req.ReqBoardInsertDto;
import com.kh.homework0829.board.dto.req.ReqBoardUpdateDto;
import com.kh.homework0829.member.entity.MemberEntity;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;

@Entity
@Table(name = "BOARD")
@SequenceGenerator(name = "boardSeqGen", sequenceName = "SEQ_BOARD", allocationSize = 1)
@Getter
public class BoardEntity {

    //=====================================    필드    ===========================================

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "boardSeqGen")
    private Long no;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String content;

    @Column
    private LocalDateTime createAt;

    @Column
    private String delYn;

    @Column
    private int hit;

    @ManyToOne
    @JoinColumn(name = "writerNo", nullable = false)
    private MemberEntity writer;

    //=====================================    생성자    ===========================================

    public BoardEntity(){
        this.createAt = LocalDateTime.now();
        this.delYn = "N";
    }

    //=====================================    메서드    ===========================================

    public static BoardEntity from(ReqBoardInsertDto reqDto, MemberEntity userEntity) {
        BoardEntity boardEntity = new BoardEntity();
        boardEntity.title = reqDto.getTitle();
        boardEntity.content = reqDto.getContent();
        boardEntity.writer = userEntity;
        return boardEntity;
    }

    public void increaseHit() {
        this.hit++;
    }

    public void update(ReqBoardUpdateDto reqDto) {
        this.title = reqDto.getTitle();
        this.content = reqDto.getContent();
    }

    public void delete() {
        this.delYn = "Y";
    }
}