package com.engineeringdigest.RestApi.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name =  "users")
public class User {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    private int id;
    @Column(name = "name")
    private String fullname;
    private int age;
}
