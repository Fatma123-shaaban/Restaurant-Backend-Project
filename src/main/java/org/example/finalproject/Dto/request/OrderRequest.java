package org.example.finalproject.Dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class OrderRequest {
    @NotNull(message="Table number is required")
    @Min(value=1, message="Table number must be at least 1")
    @Max(value=50, message="Table number must not exceed 50")
    private Integer tableNumber;
}
