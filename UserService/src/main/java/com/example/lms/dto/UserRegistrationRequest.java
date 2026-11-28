package com.example.lms.dto;

import java.time.LocalDate;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.example.lms.enums.Gender;


public class UserRegistrationRequest {

	 @NotBlank(message = "First name is required")
	    @Size(max = 50)
	    private String firstName;

	    @Size(max = 50)
	    private String middleName;

	    @NotBlank(message = "Last name is required")
	    @Size(max = 50)
	    private String lastName;

	    @NotBlank(message = "Mobile number is required")
	    @Pattern(regexp = "^[0-9]{10}$",
	             message = "Mobile number must have 10 Digits")
	    private String mobilenumber;

	    @NotBlank(message = "Email is required")
	    @Email(message = "Enter a valid email address")
	    @Size(max = 20)
	    private String email;

	    @NotBlank(message = "Password is required")
	    @Size(min = 8, max = 255)
	    private String password;

	    @Past(message = "Date of birth must be in the past")
	    private LocalDate dateOfBirth;

	    @NotNull(message = "Gender is required")
	    private Gender gender;

	    @Pattern(regexp = "^[0-9]{12}$",
	             message = "Aadhaar number must contain 12 digits")
	    private String aadhaarNumber;

	    @Pattern(regexp = "^[A-Z]{5}[0-9]{4}[A-Z]$",
	             message = "Enter a valid PAN number")
	    private String panNumber;

	    private String profilePhoto;

}
