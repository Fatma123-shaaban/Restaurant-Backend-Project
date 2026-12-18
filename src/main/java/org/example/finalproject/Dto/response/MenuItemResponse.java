package org.example.finalproject.Dto.response;

import lombok.*;

@AllArgsConstructor @Getter
public class MenuItemResponse {
    private Long id;
    private String name;
    private Integer price;
    private Boolean available;
    private Long categoryId;
}