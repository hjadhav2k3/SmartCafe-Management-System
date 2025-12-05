package com.cafe.entites;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String username;

    @Column(length = 15)
    private String phone;

    @Column(nullable = false)
    private String password;

    private String role = "USER";  // default
}
