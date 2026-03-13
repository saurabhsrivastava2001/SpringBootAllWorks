package in.cg.main.service;

import java.util.List;



import in.cg.main.dto.EmployeeDto;
import in.cg.main.dto.EmployeeViewDto;

public interface EmployeeService {
	public EmployeeDto createEmployee(EmployeeDto dto);

	public List<EmployeeViewDto> getAllEmployees();

	public EmployeeDto updateEmployee(int id, EmployeeDto dto);

	public void deleteEmployee(int id);
	
	public EmployeeViewDto getEmployeeById(int id);
}
