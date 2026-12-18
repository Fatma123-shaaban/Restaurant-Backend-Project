package org.example.finalproject.Dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter @AllArgsConstructor
public class OrderResponse {
    private Long id;
    private Integer tableNumber;
    private LocalDateTime orderedAt;
    private String status;
}