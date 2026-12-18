package org.example.finalproject.Dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter @AllArgsConstructor
public class OrderItemsResponse {

    private List<OrderItemResponse> items;
    private Integer totalPrice;
}
