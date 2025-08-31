package com.kh.homework0829.board.controller;


import com.kh.homework0829.board.dto.req.ReqBoardDeleteDto;
import com.kh.homework0829.board.dto.req.ReqBoardInsertDto;
import com.kh.homework0829.board.dto.req.ReqBoardUpdateDto;
import com.kh.homework0829.board.dto.resp.RespBoardDetailDto;
import com.kh.homework0829.board.dto.resp.RespBoardListDto;
import com.kh.homework0829.board.service.BoardService;
import com.kh.homework0829.member.dto.resp.RespMemberLoginDto;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/board")
public class BoardApiController {

    private final BoardService service;

    @PostMapping
    public void insert(@RequestBody ReqBoardInsertDto reqDto, HttpSession session){
        Long loginMemberNo = ((RespMemberLoginDto) session.getAttribute("loginMember")).getNo();
        service.insert(reqDto, loginMemberNo);
    }

    @GetMapping
    public List<RespBoardListDto> getBoardList(){
        return service.getBoardList();
    }

    @GetMapping("{no}")
    public RespBoardDetailDto getBoardByNo(@PathVariable Long no){
        return service.getBoardByNo(no);
    }

    @PutMapping
    public void updateBoard(@RequestBody ReqBoardUpdateDto reqDto, HttpSession session){
        Long loginMemberNo = ((RespMemberLoginDto) session.getAttribute("loginMember")).getNo();
        service.updateBoard(reqDto, loginMemberNo);
    }

    @DeleteMapping
    public void deleteBoard(@RequestBody ReqBoardDeleteDto reqDto, HttpSession session){
        Long loginMemberNo = ((RespMemberLoginDto) session.getAttribute("loginMember")).getNo();
        service.deleteBoard(reqDto, loginMemberNo);
    }

}
