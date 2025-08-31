package com.kh.homework0829.board.service;


import com.kh.homework0829.board.dto.req.ReqBoardDeleteDto;
import com.kh.homework0829.board.dto.req.ReqBoardInsertDto;
import com.kh.homework0829.board.dto.req.ReqBoardUpdateDto;
import com.kh.homework0829.board.dto.resp.RespBoardDetailDto;
import com.kh.homework0829.board.dto.resp.RespBoardListDto;
import com.kh.homework0829.board.entity.BoardEntity;
import com.kh.homework0829.board.exception.BoardException;
import com.kh.homework0829.board.repository.BoardRepository;
import com.kh.homework0829.member.entity.MemberEntity;
import com.kh.homework0829.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class BoardService {

    private final BoardRepository repository;
    private final MemberRepository memberRepository;

    public void insert(ReqBoardInsertDto reqDto, Long loginMemberNo) {
        MemberEntity userEntity = memberRepository.findMemberByNo(loginMemberNo);
        BoardEntity entity = BoardEntity.from(reqDto, userEntity);
        repository.insert(entity);
    }

    public List<RespBoardListDto> getBoardList() {
        return repository.getBoardList().stream().map(RespBoardListDto::from).toList();
    }

    public RespBoardDetailDto getBoardByNo(Long no) {
        BoardEntity selectedBoardEntity = repository.getBoardByNo(no);
        selectedBoardEntity.increaseHit();
        return RespBoardDetailDto.from(selectedBoardEntity);
    }

    public void updateBoard(ReqBoardUpdateDto reqDto, Long loginMemberNo) {
        BoardEntity selectedBoardEntity = repository.getBoardByNo(reqDto.getNo());
        if(selectedBoardEntity.getWriter().getNo() != loginMemberNo){
            throw new BoardException("[HW-BOARD-001] login member no is not equal to the board writer number in update.");
        }
        selectedBoardEntity.update(reqDto);
    }

    public void deleteBoard(ReqBoardDeleteDto reqDto, Long loginMemberNo) {
        BoardEntity selectedBoardEntity = repository.getBoardByNo(reqDto.getNo());
        if(selectedBoardEntity.getWriter().getNo() != loginMemberNo){
            throw new BoardException("[HW-BOARD-002] login member no is not equal to the board writer number in delete.");
        }
        selectedBoardEntity.delete();
    }
}