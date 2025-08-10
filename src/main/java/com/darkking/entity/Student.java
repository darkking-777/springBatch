package com.darkking.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "student" , schema = "yono_mf")
public class Student {

    @Id
    @Column(name = "s_id")
    private String id;

    @Column(name = "s_name")
    private String name;
}
