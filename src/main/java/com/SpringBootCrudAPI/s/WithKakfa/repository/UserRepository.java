package com.SpringBootCrudAPI.s.WithKakfa.repository;

import com.SpringBootCrudAPI.s.WithKakfa.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
