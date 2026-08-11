package com.mysite.sbb.domain.general.content.repository;

import com.mysite.sbb.domain.general.content.entity.GeneralDiscussion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GeneralDiscussionRepository extends JpaRepository<GeneralDiscussion, Long> {
}
