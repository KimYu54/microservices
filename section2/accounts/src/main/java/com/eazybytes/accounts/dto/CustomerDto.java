package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(
        name = "Customer",
        description = "Schema to hold customer and account info"
)
public class CustomerDto {

    @Schema(
        description = "Name of the Customer",
        example = "John Doe"
    )
    @NotEmpty(message = "Name cannot be null or empty")
    @Size(min = 5, max = 50, message = "Name must be between 5 and 50 characters")
    private String name;

    @Schema(
        description = "Email address of the Customer",
        example = "joedoe@gmail.com"
    )
    @NotEmpty(message = "Email cannot be null or empty")
    @Email(message = "Invalid email address format")
    private String email;

    @Schema(
        description = "Mobile number of the Customer",
        example = "9876543210"
    )
    @NotEmpty
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile number must be 10 digits")
    private String mobileNumber;

    @Schema(
        description = "Account details of the Customer"
    )
    @Valid //handling nested dto validation
    private AccountsDto accountsDto;
}
