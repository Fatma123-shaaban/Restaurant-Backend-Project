package org.example.finalproject.Repository;
import org.example.finalproject.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CategoryRepository extends JpaRepository<Category, Long> {
    boolean existsByName(String name);
}

