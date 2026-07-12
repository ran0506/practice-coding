package com.randhir.java8.streams;

import com.randhir.practice_lombok.Employee;

import java.util.ArrayList;
import java.util.List;

public class EmployeeUtils {

    public static List<Employee> findAllEmployees(){
        List<Employee> listOfEmployees = new ArrayList<>();
        listOfEmployees.add(Employee.builder().id(1).firstName("Ram").lastName("Singh").role("Sr. Software Engineer").age(23).isManager(false).gender(Employee.Gender.Male.name()).build());
        listOfEmployees.add(Employee.builder().id(2).firstName("Kiran").lastName("Sinha").role("Sr. Software Engineer").age(24).isManager(false).gender(Employee.Gender.Transgender.name()).build());
        listOfEmployees.add(Employee.builder().id(5).firstName("Shalini").lastName("Negi").role("Sr. Software Engineer").age(23).isManager(false).gender(Employee.Gender.Female.name()).build());
        listOfEmployees.add(Employee.builder().id(3).firstName("Shilpa").lastName("Rani").role("Team Lead").age(25).isManager(false).gender(Employee.Gender.Transgender.name()).build());
        listOfEmployees.add(Employee.builder().id(4).firstName("Jai").lastName("Kishan").role("Team Lead").gender(Employee.Gender.Male.name()).age(26).isManager(false).gender(Employee.Gender.Male.name()).build());
        listOfEmployees.add(Employee.builder().id(7).firstName("Deepak").lastName("Malhotra").role("Account Delivery Manager").age(36).isManager(true).gender(Employee.Gender.Male.name()).build());
        listOfEmployees.add(Employee.builder().id(10).firstName("Rahul").lastName("Kamat").role("Account Delivery Manager").age(36).isManager(true).gender(Employee.Gender.Male.name()).build());
        listOfEmployees.add(Employee.builder().id(6).firstName("Priya").lastName("Singh").role("Software Engineer").age(21).isManager(false).gender(Employee.Gender.Female.name()).build());
        listOfEmployees.add(Employee.builder().id(8).firstName("Rohan").lastName("Rajdar").role("Software Engineer").age(21).isManager(false).gender(Employee.Gender.Male.name()).build());
        listOfEmployees.add(Employee.builder().id(12).firstName("Sonal").lastName("Chopra").role("Software Engineer").age(21).isManager(false).gender(Employee.Gender.Female.name()).build());
        listOfEmployees.add(Employee.builder().id(9).firstName("Kabir").lastName("Rana").role("Project Manager").age(30).isManager(true).gender(Employee.Gender.Male.name()).build());
        listOfEmployees.add(Employee.builder().id(11).firstName("Govind").lastName("Kapoor").role("Project Manager").age(30).isManager(true).gender(Employee.Gender.Male.name()).build());
        return listOfEmployees ;
    }
}
