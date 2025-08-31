package com.kh.homework0829.member.dto.resp;

import com.kh.homework0829.member.entity.MemberEntity;
import lombok.Getter;

@Getter
public class RespMemberListDto {

    //=====================================    필드    ===========================================

    private Long no;
    private String userId;
    private String userNick;

    //=====================================    생성자    ===========================================

    //=====================================    매서드    ===========================================

    public static RespMemberListDto from(MemberEntity memberEntity){
        RespMemberListDto respDto = new RespMemberListDto();
        respDto.no = memberEntity.getNo();
        respDto.userId = memberEntity.getUserId();
        respDto.userNick = memberEntity.getUserNick();
        return respDto;
    }

}