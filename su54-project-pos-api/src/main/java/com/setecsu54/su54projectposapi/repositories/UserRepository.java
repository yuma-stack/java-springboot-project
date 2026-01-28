package com.setecsu54.su54projectposapi.repositories;

import com.setecsu54.su54projectposapi.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findUserById(int id);
}
