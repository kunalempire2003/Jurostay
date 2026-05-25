package com.devilprojects.projects.jurostay.entity;

import com.devilprojects.projects.jurostay.entity.enums.Gender;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Entity
@Setter
@Getter
public class Guest {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne()
    @JoinColumn(name="user_id")
    private User user;

    @Column(nullable=false)
    private String name;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private Integer  age;

//    @JoinTable do not define it again!!!!!
//    otherwise it will create another join table
//put join-table or column in that entity which going to own relationships!

}
