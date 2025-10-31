package com.korean.learningapp.entities;

import com.korean.learningapp.enums.RoleName;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Setter@Getter
@NoArgsConstructor@AllArgsConstructor
@Table(name = "roles")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roleId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RoleName roleName;

    public void setRoleName(RoleName roleName) {
        this.roleName = roleName;
    }
}
