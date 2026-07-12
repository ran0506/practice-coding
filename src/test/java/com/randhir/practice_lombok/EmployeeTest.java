package com.randhir.practice_lombok;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class EmployeeTest {

    private static Employee emp;

    @BeforeAll
    public static void setUpTests(){
        emp = Employee.builder().id(101).firstName("Raj").lastName("Malhotra").role("Manager").salary(100000).build();
    }

    @Test
    public void getId() {
        assertEquals(101,emp .getId());
    }

    @Test
    public void getFirstName() {
        assertEquals("Raj",emp.getFirstName());
    }

    @Test
    public void getLastName() {
        assertEquals("Malhotra",emp.getLastName());
    }

    @Test
    public void getSalary() {
        assertEquals(100000,emp.getSalary());
    }

    @Test
    public void getRole() {
        assertEquals("Manager",emp.getRole());
    }

    @Test
    public void setId() {
        Employee test = new Employee();
        test.setId(102);
        assertEquals(102,test.getId());
    }

    @Test
    public void setFirstName() {
        Employee test = new Employee();
        test.setFirstName("Tina");
        assertEquals("Tina",test.getFirstName());
    }

    @Test
    public void setLastName() {
        Employee test = new Employee();
        test.setLastName("Mishra");
        assertEquals("Mishra",test.getLastName());
    }

    @Test
    public void setSalary() {
        Employee test = new Employee();
        test.setSalary(50000);
        assertEquals(50000,test.getSalary());
    }

    @Test
    public void setRole() {
        Employee test = new Employee();
        test.setRole("Team Lead");
        assertEquals("Team Lead",test.getRole());
    }

    @Test
    public void equals() {
        Employee sameEmployee = Employee.builder().id(101).firstName("Raj").lastName("Malhotra").role("Manager").salary(100000).build();
        assertTrue(emp.equals(sameEmployee));
    }

    @Test
    protected void canEqual() {
        Employee other = Employee.builder().id(101).build();
        assertTrue(other.canEqual(emp));
    }

    @Test
    public void hashCodeTest() {
        Employee otherEmployee = Employee.builder().id(101).firstName("Raj").lastName("Malhotra").role("Manager").salary(100000).build();
        assertTrue(otherEmployee.hashCode() == emp.hashCode());
    }

    @Test
    public void toStringTest() {
        Employee otherEmployee = Employee.builder().id(101).firstName("Raj").lastName("Malhotra").role("Manager").salary(100000).build();
        assertTrue(otherEmployee.toString().equals(emp.toString()));
    }

    @Test
    public void testEmployee() {
        assertNotNull(new Employee());

    }
}
