package com.kh.homework0829.member.dto.resp;

import com.kh.homework0829.member.entity.MemberEntity;
import lombok.Getter;

@Getter
public class RespMemberLoginDto {
    //=====================================    필드    ===========================================

    private Long no;
    private String userNick;

    //=====================================    생성자    ===========================================

    //=====================================    매서드    ===========================================

    public static RespMemberLoginDto from(MemberEntity memberEntity){
        RespMemberLoginDto respDto = new RespMemberLoginDto();
        respDto.no = memberEntity.getNo();
        respDto.userNick = memberEntity.getUserNick();
        return respDto;
    }

}