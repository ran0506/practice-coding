package com.randhir.practice_lombok;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {

    private int id;
    private String firstName;
    private String lastName;
    private double salary;
    private String role;
    private boolean isManager;
    private int age;
    private String gender ;
    public enum Gender { Male, Female, Transgender} ;
}
