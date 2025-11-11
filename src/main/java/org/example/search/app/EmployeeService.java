package org.example.search.app;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

  private final Map<Long, Employee> employeeMap = new HashMap<>();

  public EmployeeService() {
    // Seed sample data
    Employee e1 = new Employee(1L, "John Doe", 30, "555-1111",
        java.time.LocalDate.of(2020, 5, 10), 50000.0, true, "john@example.com", "IT", "Developer", 2L,
        new java.math.BigDecimal("5000"), "EMP001", java.time.LocalDateTime.now(), java.time.LocalDateTime.now(), "Good dev",
        4.5, true, 1, true, "123 Street", "USA", "Male", "Bachelor", "Permanent", "Jane Doe");
    Employee e2 = new Employee(2L, "Mary Smith", 40, "555-2222",
        java.time.LocalDate.of(2018, 3, 20), 70000.0, true, "mary@example.com", "HR", "Manager", null,
        new java.math.BigDecimal("7000"), "EMP002", java.time.LocalDateTime.now(), java.time.LocalDateTime.now(), "HR Head",
        4.8, true, 2, true, "456 Avenue", "Canada", "Female", "Master", "Permanent", "John Smith");

    employeeMap.put(e1.getId(), e1);
    employeeMap.put(e2.getId(), e2);
  }

  public List<Employee> searchEmployees(Map<String, String> filters) {
    return employeeMap.values().stream()
        .filter(employee -> matchesFilters(employee, filters))
        .collect(Collectors.toList());
  }

  private boolean matchesFilters(Employee emp, Map<String, String> filters) {
    for (Map.Entry<String, String> entry : filters.entrySet()) {
      try {
        var field = Employee.class.getDeclaredField(entry.getKey());
        field.setAccessible(true);
        Object value = field.get(emp);
        if (value == null) return false;
        if (!value.toString().equalsIgnoreCase(entry.getValue()))
          return false;
      } catch (NoSuchFieldException | IllegalAccessException e) {
        return false;
      }
    }
    return true;
  }
}
