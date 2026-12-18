package org.example.finalproject.Dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.example.finalproject.models.OrderStatus;

@Getter
@Setter
public class OrderStatusRequest {

    @NotNull(message="Status is required")
    private OrderStatus status;
}