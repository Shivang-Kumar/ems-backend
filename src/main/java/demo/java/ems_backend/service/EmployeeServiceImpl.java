package demo.java.ems_backend.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;

import demo.java.ems_backend.dto.EmployeeDto;
import demo.java.ems_backend.entity.Employee;
import demo.java.ems_backend.mapper.EmployeeMapper;
import demo.java.ems_backend.repository.EmployeeRepository;
import demo.java.ems_backend.service.EmployeeService;
import exceptions.ResourceNotFoundException;
import lombok.AllArgsConstructor;


@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

	private EmployeeRepository employeeRepository;
	
	
	
	@Override
	public EmployeeDto createEmployee(EmployeeDto employeeDto) {
		Employee employee =EmployeeMapper.mapToEmployee(employeeDto);
		Employee savedEmployee=employeeRepository.save(employee);
		return EmployeeMapper.mapToEmployeeDto(savedEmployee);
	}



	@Override
	public EmployeeDto getEmployeeById(Long employeeId) {
		Employee employee=employeeRepository.findById(employeeId).orElseThrow(() -> new ResourceNotFoundException("Employee does not exists with given id:"+employeeId));
		return EmployeeMapper.mapToEmployeeDto(employee);
	}



	@Override
	public List<EmployeeDto> getAllEmployees() {
	List<Employee> employees=employeeRepository.findAll();
	return employees.stream().map((employee) -> EmployeeMapper.mapToEmployeeDto(employee)).collect(Collectors.toList());
	
	}



	@Override
	public EmployeeDto updateEmployee(Long employeeId, EmployeeDto updatedEmployee) {
		Employee employee=employeeRepository.findById(employeeId).orElseThrow(
				() -> new ResourceNotFoundException("Employee with given id does not exist"+employeeId)
				);
	
		employee.setFirstName(updatedEmployee.getFirstName());
		employee.setLastName(updatedEmployee.getLastName());
		employee.setEmail(updatedEmployee.getEmail());
		
		Employee updatedEmployeeObj =employeeRepository.save(employee);
		return EmployeeMapper.mapToEmployeeDto(updatedEmployeeObj);
		
	}



	@Override
	public void deleteEmployee(Long employeeID) {
		
		Employee employee=employeeRepository.findById(employeeID).orElseThrow(
				() -> new ResourceNotFoundException("Employee with given id does not exist"+employeeID)
				);
		
		employeeRepository.deleteById(employeeID);
		
		
	}

}
