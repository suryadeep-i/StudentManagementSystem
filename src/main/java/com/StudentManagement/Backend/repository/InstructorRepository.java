package com.StudentManagement.Backend.repository;

import com.StudentManagement.Backend.entity.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InstructorRepository extends JpaRepository<Instructor,Long> {
    public Optional<Instructor> findByUsersId(Long userId);
}
