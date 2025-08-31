package com.kh.homework0829.board.dto.resp;

import com.kh.homework0829.board.entity.BoardEntity;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class RespBoardDetailDto {

    //=====================================    필드    ===========================================

    private Long no;
    private String title;
    private String content;
    private LocalDateTime createAt;
    private int hit;

    //=====================================    생성자    ===========================================

    //=====================================    매서드    ===========================================

    public static RespBoardDetailDto from(BoardEntity boardEntity){
        RespBoardDetailDto respDto = new RespBoardDetailDto();
        respDto.no = boardEntity.getNo();
        respDto.title = boardEntity.getTitle();
        respDto.content = boardEntity.getContent();
        respDto.createAt = boardEntity.getCreateAt();
        respDto.hit = boardEntity.getHit();
        return respDto;
    }

}