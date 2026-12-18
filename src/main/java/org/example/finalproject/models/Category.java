package org.example.finalproject.models;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import java.util.List;


@Entity
@Table(name="categories")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor

public class Category {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(length=60)
    @NotBlank(message="Category name is required")
    private String name;

    @OneToMany(mappedBy="category")
    private List<MenuItem> menuItems;
}
