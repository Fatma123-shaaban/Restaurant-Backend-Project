package org.example.finalproject.Dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class OrderItemRequest {
    @NotNull(message="Menu item ID is required")
    @Positive(message="Menu item ID must be positive")
    private Long menuItemId;

    @NotNull(message="Quantity is required")
    @Min(value=1, message="Quantity must be at least 1")
    @Max(value=20, message="Quantity cannot exceed 20")
    private Integer quantity;
}



