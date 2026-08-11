package com.mysite.sbb.domain.qna.answer.content.repository;

import com.mysite.sbb.domain.qna.answer.content.entity.Answer;
import lombok.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface AnswerRepository extends JpaRepository<Answer, Integer> {

    Page<Answer> findAll(@NonNull Pageable pageable);

    @Query(value = """
    SELECT DISTINCT A FROM Answer A
    LEFT OUTER JOIN SiteUser U ON A.author = U
    LEFT OUTER JOIN Question Q ON A.question = Q
    WHERE A.content LIKE %:kw%
        OR U.username LIKE %:kw%
        OR Q.subject LIKE %:kw%
        OR Q.content LIKE %:kw%
    """,
            countQuery = """
    SELECT COUNT(DISTINCT A) FROM Answer A
    LEFT OUTER JOIN SiteUser U ON A.author = U
    LEFT OUTER JOIN Question Q ON A.question = Q
    WHERE A.content LIKE %:kw%
        OR U.username LIKE %:kw%
        OR Q.subject LIKE %:kw%
        OR Q.content LIKE %:kw%
    """)
    Page<Answer> findAllByKeyword(String kw, Pageable pageable);
}
