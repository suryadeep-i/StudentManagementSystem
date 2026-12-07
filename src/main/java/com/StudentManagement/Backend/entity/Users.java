package com.StudentManagement.Backend.entity;

import com.StudentManagement.Backend.util.enums.ROLES;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name="users")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private String password;

    private String email;

    @Builder.Default private boolean active=true;

    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    private ROLES role;

    @Column(name="created_at")
    @Builder.Default private LocalDate createdAt=LocalDate.now();

    @Column(name="last_login")
    private LocalDate lastLogin;

    @OneToOne(mappedBy = "users", cascade = CascadeType.ALL)
    private Instructor instructor;

    @OneToOne(mappedBy = "users", cascade = CascadeType.ALL)
    private Student student;

}

