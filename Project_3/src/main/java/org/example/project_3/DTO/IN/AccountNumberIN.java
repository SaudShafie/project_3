package org.example.project_3.DTO.IN;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class AccountNumberIN {

    @NotEmpty(message = "Account number must not be empty")
    @Pattern(regexp = "\\d{4}-\\d{4}-\\d{4}-\\d{4}", message = "Account number must follow XXXX-XXXX-XXXX-XXXX format")
    private String accountNumber;
}
