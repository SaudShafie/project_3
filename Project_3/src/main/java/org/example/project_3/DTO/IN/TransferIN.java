package org.example.project_3.DTO.IN;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
public class TransferIN {

    @NotNull(message = "Source account id must not be null")
    private Integer fromAccountId;

    @NotEmpty(message = "Destination account number must not be empty")
    private String toAccountNumber;

    @NotNull(message = "Amount must not be null")
    @DecimalMin(value = "0.01", inclusive = true, message = "Amount must be greater than zero")
    private BigDecimal amount;
}
