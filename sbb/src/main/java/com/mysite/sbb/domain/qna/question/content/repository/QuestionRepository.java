package com.mysite.sbb.domain.qna.question.content.repository;

import com.mysite.sbb.domain.qna.question.content.entity.Question;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Integer> {
    Page<Question> findAll(@NonNull Pageable pageable);

    @Query("""
        SELECT DISTINCT Q FROM Question Q
        LEFT OUTER JOIN SiteUser U1 ON Q.author=U1
        LEFT OUTER JOIN Answer A ON  A.question=Q
        LEFT OUTER JOIN SiteUser U2 ON A.author=U2
        WHERE Q.subject LIKE %:kw%
            OR Q.content LIKE %:kw%
            OR U1.username LIKE %:kw%
            OR A.content LIKE %:kw%
            OR U2.username LIKE %:kw%""")
    Page<Question> findAllByKeyword(String kw, Pageable pageable);
}
