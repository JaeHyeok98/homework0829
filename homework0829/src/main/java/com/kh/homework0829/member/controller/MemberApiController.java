package com.kh.homework0829.member.controller;

import com.kh.homework0829.member.dto.req.ReqMemberJoinDto;
import com.kh.homework0829.member.dto.req.ReqMemberLoginDto;
import com.kh.homework0829.member.dto.req.ReqMemberUpdateDto;
import com.kh.homework0829.member.dto.resp.RespMemberDetailDto;
import com.kh.homework0829.member.dto.resp.RespMemberListDto;
import com.kh.homework0829.member.dto.resp.RespMemberLoginDto;
import com.kh.homework0829.member.service.MemberService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/member")
public class MemberApiController {

    private final MemberService service;

    @PostMapping("/join")
    public void join(@RequestBody ReqMemberJoinDto reqDto){
        service.join(reqDto);
    }

    @PostMapping("/login")
    public RespMemberLoginDto login(@RequestBody ReqMemberLoginDto reqDto, HttpSession session){
        RespMemberLoginDto loginMember = service.login(reqDto);
        session.setAttribute("loginMember", loginMember);
        return loginMember;
    }

    @GetMapping()
    public List<RespMemberListDto> findMemberList(){
        return service.findMemberList();
    }

    @GetMapping("{no}")
    public RespMemberDetailDto findMemberByNo(@PathVariable Long no){
        return service.findMemberByNo(no);
    }

    @PutMapping
    public void update(@RequestBody ReqMemberUpdateDto reqDto, HttpSession session){
        Long loginMemberNo = ((RespMemberLoginDto) session.getAttribute("loginMember")).getNo();
        service.update(reqDto, loginMemberNo);
    }

    @DeleteMapping
    public void quit(HttpSession session){
        Long loginMemberNo = ((RespMemberLoginDto) session.getAttribute("loginMember")).getNo();
        service.quit(loginMemberNo);
    }

}