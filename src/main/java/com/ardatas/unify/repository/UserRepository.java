package com.ardatas.unify.repository;

import com.ardatas.unify.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {


}
