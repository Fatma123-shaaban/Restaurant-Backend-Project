package org.example.finalproject.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "menu_items")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class MenuItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String name;

    @Column(nullable = false)
    private Integer price;

    @Column(nullable = false)
    private Boolean available;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;
}