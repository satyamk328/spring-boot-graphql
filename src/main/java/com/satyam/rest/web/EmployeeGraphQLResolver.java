package com.satyam.rest.web;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.satyam.rest.vo.ApiResponse;
import com.satyam.rest.vo.EmployeeVo;
import com.satyam.service.EmployeeService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class EmployeeGraphQLResolver {

	private final EmployeeService employeeService;

	// ---------- QUERY ----------
	@QueryMapping
	public ApiResponse<Page<EmployeeVo>> employees(@Argument Integer page, @Argument Integer size) {
		int pageNo = (page != null) ? page : 0;
		int pageSize = (size != null) ? size : 10;
		ApiResponse<Page<EmployeeVo>> apiResponse = ApiResponse.success(employeeService.search(pageNo, pageSize));
		return apiResponse;
	}

	// ---------- MUTATIONS ----------
	@MutationMapping
	public ApiResponse<EmployeeVo> addEmployee(@Argument EmployeeVo input) {
		return ApiResponse.success(employeeService.add(input));
	}

	@MutationMapping
	public ApiResponse<EmployeeVo> updateEmployee(@Argument EmployeeVo input) {
		return ApiResponse.success(employeeService.update(input));
	}

	@MutationMapping
	public ApiResponse<EmployeeVo> updateEmployeeStatus(@Argument UUID id, @Argument String status) {
		return ApiResponse.success(employeeService.updateStatus(id, status));
	}

	@MutationMapping
	public ApiResponse<EmployeeVo> deleteEmployee(@Argument UUID id) {
		return ApiResponse.success(employeeService.delete(id));
	}
}