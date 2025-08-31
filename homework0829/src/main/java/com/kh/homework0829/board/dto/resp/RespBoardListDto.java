package com.kh.homework0829.board.dto.resp;

import com.kh.homework0829.board.entity.BoardEntity;
import lombok.Getter;

@Getter
public class RespBoardListDto {
    //=====================================    필드    ===========================================

    private Long no;
    private String title;
    private int hit;
    private String writerNick;

    //=====================================    생성자    ===========================================

    //=====================================    매서드    ===========================================

    public static RespBoardListDto from(BoardEntity entity){
        RespBoardListDto respDto = new RespBoardListDto();
        respDto.no = entity.getNo();
        respDto.title = entity.getTitle();
        respDto.hit = entity.getHit();
        respDto.writerNick = entity.getWriter().getUserNick();
        return respDto;
    }

}