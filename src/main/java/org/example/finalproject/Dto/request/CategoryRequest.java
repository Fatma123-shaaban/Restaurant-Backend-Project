package org.example.finalproject.Dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter
public class CategoryRequest {

    @NotBlank(message = "Category name is required")
    @Size(max = 60, message = "Category name must not exceed 60 characters")
    private String name;
}