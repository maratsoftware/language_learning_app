package com.diploma.server.repositories.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.diploma.server.models.user.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
}
