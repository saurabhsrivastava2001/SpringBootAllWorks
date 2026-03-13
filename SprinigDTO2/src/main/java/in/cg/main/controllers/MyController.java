
package in.cg.main.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.cg.main.dto.EmployeeDto;
import in.cg.main.dto.EmployeeViewDto;
import in.cg.main.service.EmployeeService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/employees")
public class MyController{

    private final EmployeeService employeeService;

    public MyController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public EmployeeDto create(@Valid @RequestBody EmployeeDto dto) {
        return employeeService.createEmployee(dto);
    }

    
    @PutMapping("/{id}")
    public EmployeeDto update(@PathVariable int id,
                              @RequestBody EmployeeDto dto) {
        return employeeService.updateEmployee(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        employeeService.deleteEmployee(id);
        return "Employee deleted";
    }

    @GetMapping("/{id}")
    public EmployeeViewDto getById(@PathVariable int id) {
        return employeeService.getEmployeeById(id);
    }
}
