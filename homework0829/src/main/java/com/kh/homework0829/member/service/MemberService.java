package com.kh.homework0829.member.service;

import com.kh.homework0829.member.dto.req.ReqMemberJoinDto;
import com.kh.homework0829.member.dto.req.ReqMemberLoginDto;
import com.kh.homework0829.member.dto.req.ReqMemberUpdateDto;
import com.kh.homework0829.member.dto.resp.RespMemberDetailDto;
import com.kh.homework0829.member.dto.resp.RespMemberListDto;
import com.kh.homework0829.member.dto.resp.RespMemberLoginDto;
import com.kh.homework0829.member.entity.MemberEntity;
import com.kh.homework0829.member.exception.MemberException;
import com.kh.homework0829.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository repository;

    public void join(ReqMemberJoinDto reqDto) {
        MemberEntity entity = MemberEntity.from(reqDto);
        repository.join(entity);
    }

    public RespMemberLoginDto login(ReqMemberLoginDto reqDto) {
        MemberEntity loginMemberEntity = repository.login(reqDto);
        if(loginMemberEntity == null){
            throw new MemberException("[HW-MEMBER-001] login Member is null.");
        }
        return RespMemberLoginDto.from(loginMemberEntity);
    }

    public List<RespMemberListDto> findMemberList() {
        List<MemberEntity> memberEntityList = repository.findMemberList();
        return memberEntityList.stream().map(RespMemberListDto::from).toList();

    }

    public RespMemberDetailDto findMemberByNo(Long no) {
        MemberEntity selectedMemberEntity = repository.findMemberByNo(no);
        return RespMemberDetailDto.from(selectedMemberEntity);

    }

    public void update(ReqMemberUpdateDto reqDto, Long loginMemberNo) {
        MemberEntity userEntity = repository.findMemberByNo(loginMemberNo);
        userEntity.update(reqDto);
    }

    public void quit(Long loginMemberNo) {
        MemberEntity userEntity = repository.findMemberByNo(loginMemberNo);
        userEntity.delete();
    }
}
