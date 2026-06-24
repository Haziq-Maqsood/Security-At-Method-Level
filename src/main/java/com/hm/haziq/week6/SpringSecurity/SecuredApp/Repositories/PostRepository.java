package com.hm.haziq.week6.SpringSecurity.SecuredApp.Repositories;

import com.hm.haziq.week6.SpringSecurity.SecuredApp.Entities.PostsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<PostsEntity, Long> {
}
