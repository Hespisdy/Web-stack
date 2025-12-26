package net.AjitBal.ems.service.imp;

import lombok.AllArgsConstructor;
import net.AjitBal.ems.dto.EmployeeDto;
import net.AjitBal.ems.entity.Employee;
import net.AjitBal.ems.exception.ResourceNotFoundException;
import net.AjitBal.ems.mapper.EmployeeMapper;
import net.AjitBal.ems.repository.EmployeeRepository;
import net.AjitBal.ems.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EmployeeServiceImp implements EmployeeService {

    private EmployeeRepository employeeRepository;

    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {

        Employee employee = EmployeeMapper.mapTOEmployee(employeeDto);
        Employee savedEmployee = employeeRepository.save(employee);
        return EmployeeMapper.mapToEmployeeDto(savedEmployee);
    }

    @Override
    public EmployeeDto getEmployeeById(Long employeeId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee is not exits with given id : "+ employeeId));
        return EmployeeMapper.mapToEmployeeDto((employee));
    }

    @Override
    public List<EmployeeDto> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        return employees.stream().map(EmployeeMapper::mapToEmployeeDto)
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeDto updateEmployee(Long employeeId, EmployeeDto updatedEmployee) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee is not found by given id: " +employeeId));

        employee.setFirstName(updatedEmployee.getFirstName());
        employee.setLastName(updatedEmployee.getLastName());
        employee.setEmail(updatedEmployee.getEmail());

        Employee updatedEmployeeObj = employeeRepository.save(employee);
        return EmployeeMapper.mapToEmployeeDto(updatedEmployeeObj);
    }

    @Override
    public void deleteEmployee(Long employeeID) {
        Employee employee = employeeRepository.findById(employeeID)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee doesn't exits, id: "+ employeeID));

        employeeRepository.deleteById(employeeID);
    }

}



