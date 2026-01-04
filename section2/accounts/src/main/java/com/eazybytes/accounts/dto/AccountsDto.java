package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(
        name = "Accounts",
        description = "Schema to hold account info"
)
public class AccountsDto {

    @Schema(
        description = "Account number of EazyBank account",
        example = "1234567890"
    )
    @NotNull(message = "AccountNumber cannot be null")
    @Min(value = 1_000_000_000L, message = "Account number must be a 10-digit number")
    @Max(value = 9_999_999_999L, message = "Account number must be a 10-digit number")
    private Long accountNumber;

    @Schema(
        description = "Type of EazyBank account",
        example = "Savings"
    )
    @NotEmpty(message = "Account type cannot be null or empty")
    private String accountType;

    @Schema(
        description = "Branch address of EazyBank account",
        example = "123, Main Street, Springfield"
    )
    @NotEmpty(message = "Branch address cannot be null or empty")
    private String branchAddress;
}
