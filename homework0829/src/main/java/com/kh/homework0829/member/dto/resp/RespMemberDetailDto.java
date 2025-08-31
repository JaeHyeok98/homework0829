package com.kh.homework0829.member.dto.resp;

import com.kh.homework0829.board.dto.resp.RespBoardListDto;
import com.kh.homework0829.member.entity.MemberEntity;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
public class RespMemberDetailDto {
    //=====================================    필드    ===========================================

    private Long no;
    private String userId;
    private String userNick;
    private LocalDateTime createAt;
    private List<RespBoardListDto> respBoardListDtoList;

    //=====================================    생성자    ===========================================

    //=====================================    매서드    ===========================================

    public static RespMemberDetailDto from(MemberEntity memberEntity) {
        RespMemberDetailDto respDto = new RespMemberDetailDto();
        respDto.no = memberEntity.getNo();
        respDto.userId = memberEntity.getUserId();
        respDto.userNick = memberEntity.getUserNick();
        respDto.createAt = memberEntity.getCreateAt();
        respDto.respBoardListDtoList = memberEntity.getBoardEntityList()
                .stream()
                .map(RespBoardListDto::from)
                .toList();
        return respDto;
    }
}
