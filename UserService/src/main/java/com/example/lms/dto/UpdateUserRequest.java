package com.example.lms.dto;

import java.time.LocalDate;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.example.lms.enums.Gender;


public class UpdateUserRequest {

	  @NotBlank(message="First Name is mandatory")
	    @Size(max=50)
	    private String firstName;

	    @Size(max=50)
	    private String middleName;

	    @NotBlank(message="Last Name is mandatory")
	    @Size(max=50)
	    private String lastName;

	    @NotBlank(message="Mobile Number is mandatory")
	    @Pattern(regexp="^[0-9]{10}$", message="Mobile Number should be 10 digits")
	    private String mobilenumber;

	    @NotBlank(message="Email is mandatory")
	    @Email(message="Please enter valid email")
	    @Size(max=20)
	    private String email;

	    private LocalDate dateOfBirth;

	    @NotNull(message="Gender is mandatory")
	    private Gender gender;

	    @Pattern(regexp="^[0-9]{12}$", message="Aadhaar Number should be 12 digits")
	    private String aadhaarNumber;

	    @Pattern(regexp="^[A-Z]{5}[0-9]{4}[A-Z]{1}$", message="Please enter valid PAN Number")
	    private String panNumber;

	    private String profilePhoto;

	    private Long branchId;
	
}
