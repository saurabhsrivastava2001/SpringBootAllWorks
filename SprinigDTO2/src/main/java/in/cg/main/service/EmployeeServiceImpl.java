package in.cg.main.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import in.cg.main.dto.AddressDto;
import in.cg.main.dto.EmployeeDto;
import in.cg.main.dto.EmployeeViewDto;
import in.cg.main.entities.Address;
import in.cg.main.entities.Employee;
import in.cg.main.repositories.*;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepo er;

    public EmployeeServiceImpl(EmployeeRepo employeeRepository) {
        this.er = employeeRepository;
    }

	@Override
	public EmployeeDto createEmployee(EmployeeDto dto) {
		// DTO → Entity
        Employee emp = new Employee();
        emp.setEmpName(dto.getEmpName());
        emp.setEmail(dto.getEmail());
        emp.setEmpSal(dto.getEmpSal());
        emp.setDesignation(dto.getDesignation());

        AddressDto addressDto = dto.getAddress();
        Address address = new Address();
        address.setCity(addressDto.getCity());
        address.setState(addressDto.getState());
        address.setPincode(addressDto.getPincode());

        emp.setAddress(address);

        Employee saved = er.save(emp);

        // Entity → DTO (response)
        EmployeeDto response = new EmployeeDto();
        response.setEmpId(saved.getEmpId());
        response.setEmpName(saved.getEmpName());
        response.setEmail(saved.getEmail());
        response.setEmpSal(saved.getEmpSal());
        response.setDesignation(saved.getDesignation());

        AddressDto resAddress = new AddressDto();
        resAddress.setCity(saved.getAddress().getCity());
        resAddress.setState(saved.getAddress().getState());
        resAddress.setPincode(saved.getAddress().getPincode());

        response.setAddress(resAddress);

        return response;
	}



	@Override
	public EmployeeDto updateEmployee(int id, EmployeeDto dto) {
		Employee emp = er.findById(id)
	            .orElseThrow(() -> new RuntimeException("Employee not found"));

	    emp.setEmpName(dto.getEmpName());
	    emp.setEmail(dto.getEmail());
	    emp.setEmpSal(dto.getEmpSal());
	    emp.setDesignation(dto.getDesignation());

	    Address address = emp.getAddress();
	    address.setCity(dto.getAddress().getCity());
	    address.setState(dto.getAddress().getState());
	    address.setPincode(dto.getAddress().getPincode());

	    Employee updated = er.save(emp);

	    return dto;
	}

	@Override
	public void deleteEmployee(int id) {
		  Employee emp = er.findById(id)
		            .orElseThrow(() -> new RuntimeException("Employee not found"));

		    er.delete(emp);
		
	}

	@Override
	public EmployeeViewDto getEmployeeById(int id) {

	    Employee emp = er.findById(id)
	            .orElseThrow(() -> new RuntimeException("Employee not found"));

	    EmployeeViewDto dto = new EmployeeViewDto();
	    dto.setEmpName(emp.getEmpName());
	    dto.setEmail(emp.getEmail());

	    AddressDto addressDto = new AddressDto();
	    addressDto.setCity(emp.getAddress().getCity());
	    addressDto.setState(emp.getAddress().getState());
	    addressDto.setPincode(emp.getAddress().getPincode());

	    dto.setAddress(addressDto);

	    return dto;
	}
	@Override
	public List<EmployeeViewDto> getAllEmployees() {

	    List<Employee> employees = er.findAll();
	    List<EmployeeViewDto> list = new ArrayList<>();

	    for (Employee emp : employees) {

	        EmployeeViewDto dto = new EmployeeViewDto();
	        dto.setEmpName(emp.getEmpName());
	        dto.setEmail(emp.getEmail());

	        AddressDto addressDto = new AddressDto();
	        addressDto.setCity(emp.getAddress().getCity());
	        addressDto.setState(emp.getAddress().getState());
	        addressDto.setPincode(emp.getAddress().getPincode());

	        dto.setAddress(addressDto);

	        list.add(dto);
	    }

	    return list;
	}
	
 
}