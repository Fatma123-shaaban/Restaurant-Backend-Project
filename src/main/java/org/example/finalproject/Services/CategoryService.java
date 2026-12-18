package org.example.finalproject.Services;

import lombok.AllArgsConstructor;
import org.example.finalproject.Dto.request.CategoryRequest;
import org.example.finalproject.Dto.response.CategoryResponse;
import org.example.finalproject.Repository.CategoryRepository;
import org.example.finalproject.exeption.DuplicateResourceException;
import org.example.finalproject.exeption.ResourceNotFoundException;
import org.example.finalproject.models.Category;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<CategoryResponse> getAllCategories(){

        return categoryRepository.findAll().stream().map(category->new CategoryResponse(category.getId(),category.getName())).toList();
    }

    public CategoryResponse getCategoryById(Long id){

        Category category=categoryRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Category not found"));

        return new CategoryResponse(category.getId(),category.getName());
    }


    public CategoryResponse createCategory(CategoryRequest request){
        if(categoryRepository.existsByName(request.getName())){
            throw new DuplicateResourceException("Category name already exists");
        }
        Category category=new Category();

        category.setName(request.getName());

        Category saved=categoryRepository.save(category);

        return new CategoryResponse(saved.getId(),saved.getName());
    }



    public CategoryResponse updateCategory(Long id, CategoryRequest request){

        Category category=categoryRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Category not found"));

        category.setName(request.getName());

        Category updated=categoryRepository.save(category);

        return new CategoryResponse(updated.getId(),updated.getName());
    }

    public void deleteCategory(Long id){

        Category category=categoryRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Category not found"));

        categoryRepository.delete(category);
    }

}