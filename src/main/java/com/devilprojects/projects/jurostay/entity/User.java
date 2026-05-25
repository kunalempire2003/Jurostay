package com.devilprojects.projects.jurostay.entity;

import com.devilprojects.projects.jurostay.entity.enums.Role;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Entity
@Getter
@Setter
//postgres internally uses table name as User so avoid using it !!
@Table(name="app_user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(unique = true,nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    private String name;

    @ElementCollection(fetch = FetchType.EAGER)//if we are storing string or array
    @Enumerated(EnumType.STRING)
    private Set<Role> roles;


}
