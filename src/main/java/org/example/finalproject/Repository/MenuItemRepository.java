package org.example.finalproject.Repository;
import org.example.finalproject.models.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
    List<MenuItem> findByCategoryId(Long categoryId);
    boolean existsByNameAndCategory_Id(String name, Long categoryId);
    boolean existsByNameAndCategory_IdAndIdNot(String name, Long categoryId, Long id);


}
