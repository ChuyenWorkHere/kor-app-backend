package com.korean.learningapp.entities;

import com.korean.learningapp.entities.common.DateAuditing;
import com.korean.learningapp.enums.GenderName;
import com.korean.learningapp.enums.Level;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "users")
@Getter@Setter
@NoArgsConstructor@AllArgsConstructor
@Builder
public class User extends DateAuditing {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(nullable = false, length = 255)
    private String password;

    @Column(length = 100)
    private String fullName;

    @Enumerated(EnumType.STRING)
    private GenderName genderName;

    private byte isLocked;

    @Column(unique = true)
    private String email;

    private LocalDate dateOfBirth;

    private String userAvatar;

    @Enumerated(EnumType.STRING)
    private Level userLevel;

    @Builder.Default
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "user_role",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn( name = "role_id"))
    private Set<Role> roles = new HashSet<>();

}
