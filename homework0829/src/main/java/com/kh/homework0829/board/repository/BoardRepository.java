package com.kh.homework0829.board.repository;

import com.kh.homework0829.board.entity.BoardEntity;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class BoardRepository {

    private final EntityManager em;

    public void insert(BoardEntity entity) {
        em.persist(entity);
    }

    public List<BoardEntity> getBoardList() {
        String jpql = """
                select b from BoardEntity b
                    where b.delYn = "N"
                """;
        return em.createQuery(jpql, BoardEntity.class)
                .getResultList();
    }

    public BoardEntity getBoardByNo(Long no) {
        return em.find(BoardEntity.class, no);
    }
}