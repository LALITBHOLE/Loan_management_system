package com.example.lms.dto;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.example.lms.enums.ModuleType;
import com.example.lms.enums.PermissionType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreatePermissionRequest {

	@NotNull(message="Permission Name is mandatory")
	private PermissionType permissionName;

	@NotNull(message="Module Name is mandatory")
	private ModuleType moduleName;

	@Size(max=255,message="Description should not Greater than 255 characters")
	private String description;
}
