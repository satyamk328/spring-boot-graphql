package com.satyam.rest.vo;

import java.util.UUID;

import lombok.Data;

@Data
public class EmployeeVo {
	
	private UUID id;
    private String firstName;
    private String lastName;
    private String email;
    private String department;
    private Double salary;
    private String status;
}
