package com.kh.homework0829.member.repository;

import com.kh.homework0829.member.dto.req.ReqMemberLoginDto;
import com.kh.homework0829.member.entity.MemberEntity;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@RequiredArgsConstructor
@Repository
public class MemberRepository {

    private final EntityManager em;

    public void join(MemberEntity entity) {
        em.persist(entity);
    }

    public MemberEntity login(ReqMemberLoginDto reqDto) {
        String jpql = """
                select m from MemberEntity m
                where m.userId = :userId
                and m.userPwd = :userPwd
                and m.delYn = 'N'
            """;
        List<MemberEntity> resultList = em.createQuery(jpql, MemberEntity.class)
                .setParameter("userId", reqDto.getUserId())
                .setParameter("userPwd", reqDto.getUserPwd())
                .getResultList();

        return resultList.isEmpty() ? null : resultList.get(0);
    }

    public List<MemberEntity> findMemberList() {
        String jpql = """
                select m from MemberEntity m
                    where m.delYn = 'N'
                    order by m.no desc
                """;
        return em.createQuery(jpql, MemberEntity.class)
                .getResultList();
    }

    public MemberEntity findMemberByNo(Long no) {
        return em.find(MemberEntity.class, no);
    }
}