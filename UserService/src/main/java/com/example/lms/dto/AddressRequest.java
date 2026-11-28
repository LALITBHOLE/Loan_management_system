package com.example.lms.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddressRequest {

	 @NotBlank(message="Address Line 1 is mandatory")
	    @Size(max=255)
	    private String addressLine1;

	    @Size(max=255)
	    private String addressLine2;

	    @Size(max=150)
	    private String landmark;

	    @NotBlank(message="City is mandatory")
	    @Size(max=100)
	    private String city;

	    @Size(max=100)
	    private String district;

	    @NotBlank(message="State is mandatory")
	    @Size(max=100)
	    private String state;

	    @NotBlank(message="Country is mandatory")
	    @Size(max=100)
	    private String country;

	    @NotBlank(message="Pin Code is mandatory")
	    @Size(max=10)
	    private String pinCode;
}
