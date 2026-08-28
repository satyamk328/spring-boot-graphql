package com.satyam.rest.mapper;

import org.springframework.stereotype.Service;

import com.satyam.entity.Employee;
import com.satyam.rest.vo.EmployeeVo;

@Service
public class EmployeeMapper {

	public EmployeeVo toVo(Employee employee) {
		EmployeeVo dto = new EmployeeVo();
		dto.setId(employee.getId());
		dto.setFirstName(employee.getFirstName());
		dto.setLastName(employee.getLastName());
		dto.setEmail(employee.getEmail());
		dto.setDepartment(employee.getDepartment());
		dto.setSalary(employee.getSalary());
		dto.setStatus(employee.getStatus());
		return dto;
	}
	
	public Employee toEntity(EmployeeVo employee) {
		Employee dto = new Employee();
		dto.setId(employee.getId());
		dto.setFirstName(employee.getFirstName());
		dto.setLastName(employee.getLastName());
		dto.setEmail(employee.getEmail());
		dto.setDepartment(employee.getDepartment());
		dto.setSalary(employee.getSalary());
		dto.setStatus(employee.getStatus());
		return dto;
	}
	
}
