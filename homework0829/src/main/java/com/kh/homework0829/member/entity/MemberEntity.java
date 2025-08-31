package com.kh.homework0829.member.entity;

import com.kh.homework0829.board.entity.BoardEntity;
import com.kh.homework0829.member.dto.req.ReqMemberJoinDto;
import com.kh.homework0829.member.dto.req.ReqMemberUpdateDto;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "MEMBER")
@SequenceGenerator(name = "memberSeqGen", sequenceName = "SEQ_MEMBER", allocationSize = 1)
@Getter
public class MemberEntity {

    //=====================================    필드    ===========================================

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "memberSeqGen")
    private Long no;

    @Column(nullable = false, unique = true, length = 100)
    private String userId;

    @Column(nullable = false, length = 100)
    private String userPwd;

    @Column(nullable = false, unique = true, length = 100)
    private String userNick;

    @Column
    private LocalDateTime createAt;

    @Column
    private String delYn;

    @OneToMany(mappedBy = "writer")
    private final List<BoardEntity> boardEntityList = new ArrayList<>();

    //=====================================    생성자    ===========================================

    public MemberEntity() {
        this.createAt = LocalDateTime.now();
        this.delYn = "N";
    }

    //=====================================    매서드    ===========================================

    public static MemberEntity from(ReqMemberJoinDto reqDto){
        // 비즈니스 로직 추가 가능
        MemberEntity memberEntity = new MemberEntity();
        memberEntity.userId = reqDto.getUserId();
        memberEntity.userPwd = reqDto.getUserPwd();
        memberEntity.userNick = reqDto.getUserNick();
        return memberEntity;
    }

    public void update(ReqMemberUpdateDto reqDto){
        // 비즈니스 로직 추가 가능
        this.userPwd = reqDto.getUserPwd();
        this.userNick = reqDto.getUserNick();
    }

    public void delete(){
        this.delYn = "Y";
    }

}
