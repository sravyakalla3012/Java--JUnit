package com.seed;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import org.junit.jupiter.api.Test;

class EmployeeServiceTest {

    EmployeeService service = new EmployeeService();

    @Test
    void testSalaryGreaterThan50000() {
        List<Employee> list = Arrays.asList(
                new Employee(1, "A", 60000),
                new Employee(2, "B", 40000)
        );

        List<String> result = service.getHighSalaryEmployeeNames(list);

        assertEquals(1, result.size());
        assertTrue(result.contains("A"));
    }

    @Test
    void testExcludeLowSalary() {
        List<Employee> list = Arrays.asList(
                new Employee(1, "A", 30000)
        );

        List<String> result = service.getHighSalaryEmployeeNames(list);

        assertTrue(result.isEmpty());
    }

    @Test
    void testEmptyList() {
        List<String> result =
                service.getHighSalaryEmployeeNames(Collections.emptyList());

        assertTrue(result.isEmpty());
    }
    
    @Test
    void testReturnedListContainsOnlyNames() {

        List<Employee> list = Arrays.asList(
                new Employee(1, "A", 60000)
        );

        List<String> result = service.getHighSalaryEmployeeNames(list);

        // Check type
        assertTrue(result.get(0) instanceof String);
    }
    
    @Test
    void testAllEmployeesMatch() {
        List<Employee> list = Arrays.asList(
                new Employee(1, "A", 70000),
                new Employee(2, "B", 80000)
        );

        List<String> result = service.getHighSalaryEmployeeNames(list);

        assertEquals(2, result.size());
    }
}