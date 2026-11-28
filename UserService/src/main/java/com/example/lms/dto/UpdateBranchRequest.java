package com.example.lms.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateBranchRequest {

	@NotBlank(message="Branch Code Should not be null")
    @Size(max=20,message="Code Limit is only 20 digits")
    private String branchCode;

    @NotBlank(message="BranchName is mandatory")
    @Size(max=100)
    private String branchName;

    @NotBlank(message="ifsc code is mandatory")
    @Size(max=20)
    private String ifscCode;

    @Size(max=100)
    private String email;

    @Size(max=15)
    private String phoneNumber;

    @Size(max=100)
    private String mangerName;

    @NotBlank(message="Address Line 1 is mandatory")
    @Size(max=255)
    private String addressLine1;

    @Size(max=255)
    private String addressLine2;

    @NotBlank(message="City is mandatory")
    @Size(max=100)
    private String city;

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
