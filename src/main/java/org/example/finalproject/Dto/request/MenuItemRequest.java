package org.example.finalproject.Dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class MenuItemRequest {
    @NotBlank(message="Menu item name is required")
    private String name;

    @NotNull(message="Price is required")
    @Positive(message="Price must be greater than zero")
    private Integer price;

    @NotNull(message="Available is required")
    private Boolean available;

    @NotNull(message="Category ID is required")
    @Positive(message="Category ID must be positive")
    private Long categoryId;
}
