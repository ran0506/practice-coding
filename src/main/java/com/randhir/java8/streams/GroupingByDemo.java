package com.randhir.java8.streams;

import com.randhir.practice_lombok.Employee;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupingByDemo {
    public static void main(String[] args) {
        List<Employee> employeeList = EmployeeUtils.findAllEmployees();
        System.out.println("***   Employees Data : Grouping By gender  ***");
        groupEmployeesByGender(employeeList).entrySet().forEach(System.out::println);
        System.out.println("\n***   Employees Data : Grouping By role  ***");
        groupEmployeesByRole(employeeList).entrySet().forEach(System.out::println);
    }

    private static Map<String, List<String>> groupEmployeesByRole(List<Employee> employeeList) {
        return employeeList
                .stream()
                .collect(Collectors.groupingBy(emp -> emp.getRole(),
                            Collectors.mapping(emp->emp.getFirstName()+" "+emp.getLastName(),
                                    Collectors.toList())));
    }

    private static Map<String,List<String>> groupEmployeesByGender(List<Employee> employeeList) {
        return employeeList.stream().collect(
                Collectors.groupingBy(emp -> emp.getGender(),
                        Collectors.mapping(emp -> emp.getFirstName()+" "+emp.getLastName(),Collectors.toList())));
    }
}
