package com.hm.haziq.week6.SpringSecurity.SecuredApp.Repositories;

import com.hm.haziq.week6.SpringSecurity.SecuredApp.Entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByEmail(String email);
}
