package org.example.project_3.DTO.IN;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateAccountIN {

    @NotNull(message = "Customer id must not be null")
    private Integer customerId;
}
