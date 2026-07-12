package com.randhir.java8.optional;

import com.randhir.practice_lombok.Employee;

import javax.swing.text.html.Option;
import java.util.Optional;

public class OptionalDemo {

    public static void main(String[] args) throws InterruptedException {
        Employee emp = Employee.builder().firstName("Sita").lastName("Ram").age(100).build();
        Optional<Employee> optionalEmployee = Optional.of(emp);
        Optional<String> optionalEmpFirstName = Optional.ofNullable(emp.getFirstName());
        Optional<String> optionalEmpRole = Optional.ofNullable(emp.getRole()); // throws Optional.Empty if value is null
        System.out.println(optionalEmployee);
        System.out.println(optionalEmpFirstName);
        System.out.println(optionalEmployee.get());
        System.out.println(optionalEmpFirstName.get());
        System.out.println(optionalEmpRole);
        if(optionalEmpRole.isPresent()){
            System.out.println(optionalEmpRole.get());
        }
        System.out.println(optionalEmpRole.orElse("Default role"));
        System.out.println(optionalEmpRole.orElseGet(() -> "Default role from supplier"));
        Thread.sleep(100000);
        System.out.println(optionalEmpRole.get());// throws NoSuchElementException if value is null
        //Optional<String> optionalNullEmpRole = Optional.of(emp.getRole()); // throws NullPointerException if value is null
        //System.out.println(optionalNullEmpRole);
    }
}
