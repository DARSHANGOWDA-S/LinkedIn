package com.goggle.linkedin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.goggle.linkedin.entity.User;

public interface UserRepository extends JpaRepository<User, Integer>{

}
