package com.kh.homework0902.book;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class BookRepository {

    private final EntityManager em;

    public void insert(BookEntity entity) {
        em.persist(entity);
    }

    public BookEntity selectOne(Long no) {
        return em.find(BookEntity.class, no);
    }

    public List<BookEntity> selectList() {
        String jpql = "select b from BookEntity b order by b.no desc";
        return em.createQuery(jpql, BookEntity.class).getResultList();
    }


}
