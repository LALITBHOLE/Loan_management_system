package com.example.lms.dto;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.example.lms.enums.RoleType;

public class CreateRoleRequest {

	 @NotNull(message="Role Name is mandatory")
	 private RoleType roleName;
	 
	 @Size(max=255,message="Description limit is 255 characters")
	 private String description;
}
