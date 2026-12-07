package com.StudentManagement.Backend.repository;

import com.StudentManagement.Backend.entity.Users;
import com.StudentManagement.Backend.util.enums.ROLES;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<Users,Long> {
    Optional<Users> findByUsername(String username);
    Optional<List<Users>> findByRole(ROLES roles);
    Optional<Users> findByEmail(String email);
}
