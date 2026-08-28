
package com.satyam.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.satyam.entity.Employee;
import com.satyam.repository.EmployeeRepository;
import com.satyam.rest.mapper.EmployeeMapper;
import com.satyam.rest.vo.EmployeeVo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

	private final EmployeeRepository employeeRepository;
	private final EmployeeMapper employeeMapper;

	@Override
	public Page<EmployeeVo> search(Integer pageNo, Integer pageSize) {
		// Default values if not provided
		int page = (pageNo != null) ? pageNo : 0;
		int size = (pageSize != null) ? pageSize : 10;
		Pageable pageable = PageRequest.of(page, size);
		Page<Employee> entityPage = employeeRepository.findAll(pageable);
		// Map each Employee to EmployeeVo and return as Page<EmployeeVo>
		return entityPage.map(employeeMapper::toVo);
	}

	@Override
	@Transactional
	public EmployeeVo add(EmployeeVo employeeVo) {
		if (employeeVo.getId() != null) {
			throw new IllegalArgumentException("ID must be null for a new employee.");
		}
		// Mandatory fields check
		if (employeeVo.getFirstName() == null || employeeVo.getLastName() == null || employeeVo.getEmail() == null) {
			throw new IllegalArgumentException("firstName, lastName, and email are required.");
		}
		Employee employee = employeeMapper.toEntity(employeeVo);
		return employeeMapper.toVo(employeeRepository.save(employee));
	}

	@Override
	@Transactional
	public EmployeeVo update(EmployeeVo employeeVo) {
		// Validation: id must not be null
		if (employeeVo.getId() == null) {
			throw new IllegalArgumentException("ID is required for updating an employee.");
		}

		Employee existing = employeeRepository.findById(employeeVo.getId())
				.orElseThrow(() -> new RuntimeException("Employee not found with id: " + employeeVo.getId()));

		if (employeeVo.getFirstName() != null)
			existing.setFirstName(employeeVo.getFirstName());
		if (employeeVo.getLastName() != null)
			existing.setLastName(employeeVo.getLastName());
		if (employeeVo.getEmail() != null)
			existing.setEmail(employeeVo.getEmail());
		if (employeeVo.getDepartment() != null)
			existing.setDepartment(employeeVo.getDepartment());
		if (employeeVo.getSalary() != null)
			existing.setSalary(employeeVo.getSalary());
		// Note: status is NOT updated here – use updateStatus() for that.
		return employeeMapper.toVo(employeeRepository.save(existing));
	}

	@Override
	@Transactional
	public EmployeeVo updateStatus(UUID id, String status) {
		// Validation
		if (id == null) {
			throw new IllegalArgumentException("ID is required.");
		}
		if (status == null || status.trim().isEmpty()) {
			throw new IllegalArgumentException("Status is required.");
		}

		Employee existing = employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

		existing.setStatus(status);
		Employee updated = employeeRepository.save(existing);
		return employeeMapper.toVo(updated);
	}

	@Override
	@Transactional
	public EmployeeVo delete(UUID id) {
		if (id == null) {
			throw new IllegalArgumentException("ID is required.");
		}
		Employee existing = employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

		employeeRepository.delete(existing);
		// Return the deleted entity (Vo) if needed
		return employeeMapper.toVo(existing);
	}

}