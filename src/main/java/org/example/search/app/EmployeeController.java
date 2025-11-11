package org.example.search.app;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

  private final EmployeeService employeeService;
  public EmployeeController(EmployeeService employeeService) {
    this.employeeService = employeeService;
  }

  @GetMapping("/search")
  public List<Employee> searchEmployees(@RequestParam Map<String, String> params) {
    return employeeService.searchEmployees(params);
  }
}
