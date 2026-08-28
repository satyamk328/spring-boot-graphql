package com.satyam.rest.web;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.satyam.rest.vo.ApiResponse;
import com.satyam.rest.vo.EmployeeVo;
import com.satyam.service.EmployeeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

	private final EmployeeService employeeService;

	@GetMapping
	public ResponseEntity<ApiResponse<Page<EmployeeVo>>> search(@RequestParam(defaultValue = "0") Integer page,
			@RequestParam(defaultValue = "10") Integer size) {
		Page<EmployeeVo> result = employeeService.search(page, size);
		ApiResponse<Page<EmployeeVo>> apiResponse = ApiResponse.success(result);
		return new ResponseEntity<ApiResponse<Page<EmployeeVo>>>(apiResponse, HttpStatusCode.valueOf(200));
	}

	@PostMapping
	public ResponseEntity<ApiResponse<EmployeeVo>> add(@RequestBody EmployeeVo employeeVo) {
		EmployeeVo created = employeeService.add(employeeVo);
		ApiResponse<EmployeeVo> apiResponse = ApiResponse.success(created);
		return new ResponseEntity<ApiResponse<EmployeeVo>>(apiResponse, HttpStatusCode.valueOf(200));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<EmployeeVo>> update(@PathVariable UUID id, @RequestBody EmployeeVo employeeVo) {
		// Set the id from path (ensures correct)
		employeeVo.setId(id);
		EmployeeVo updated = employeeService.update(employeeVo);
		ApiResponse<EmployeeVo> apiResponse = ApiResponse.success(updated);
		return new ResponseEntity<ApiResponse<EmployeeVo>>(apiResponse, HttpStatusCode.valueOf(200));
	}

	@PatchMapping("/{id}/status")
	public ResponseEntity<ApiResponse<EmployeeVo>> updateStatus(@PathVariable UUID id, @RequestParam String status) {
		EmployeeVo updated = employeeService.updateStatus(id, status);
		ApiResponse<EmployeeVo> apiResponse = ApiResponse.success(updated);
		return new ResponseEntity<ApiResponse<EmployeeVo>>(apiResponse, HttpStatusCode.valueOf(200));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<EmployeeVo>> delete(@PathVariable UUID id) {
		EmployeeVo deleted = employeeService.delete(id);
		ApiResponse<EmployeeVo> apiResponse = ApiResponse.success(deleted);
		return new ResponseEntity<ApiResponse<EmployeeVo>>(apiResponse, HttpStatusCode.valueOf(200));
	}
}