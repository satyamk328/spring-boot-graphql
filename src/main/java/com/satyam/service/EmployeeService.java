package com.satyam.service;

import java.util.UUID;

import org.springframework.data.domain.Page;

import com.satyam.rest.vo.EmployeeVo;

public interface EmployeeService {

	public Page<EmployeeVo> search(Integer pageNo, Integer pageSize);

	public EmployeeVo add(EmployeeVo employeeVo);

	public EmployeeVo update(EmployeeVo employeeVo);

	public EmployeeVo updateStatus(UUID id, String status);
	
	public EmployeeVo delete(UUID id);

}
