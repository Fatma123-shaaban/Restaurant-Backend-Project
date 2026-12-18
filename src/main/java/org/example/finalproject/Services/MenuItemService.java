package org.example.finalproject.Services;
import lombok.AllArgsConstructor;

import org.example.finalproject.Dto.request.MenuItemRequest;
import org.example.finalproject.Dto.response.MenuItemResponse;
import org.example.finalproject.models.Category;
import org.example.finalproject.models.MenuItem;
import org.example.finalproject.exeption.ConflictException;
import org.example.finalproject.exeption.ResourceNotFoundException;
import org.example.finalproject.Repository.CategoryRepository;
import org.example.finalproject.Repository.MenuItemRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;
    private final CategoryRepository categoryRepository;

    private MenuItemResponse itemResponse(MenuItem item){
        return new MenuItemResponse(item.getId(), item.getName(), item.getPrice(), item.getAvailable(), item.getCategory().getId());
    }


    public List<MenuItemResponse> getAllMenuItems(){

        return menuItemRepository.findAll().stream().map(item->itemResponse(item)).toList();
    }

    public MenuItemResponse getMenuItemById(Long id){

        MenuItem item=menuItemRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Menu item not found"));

        return itemResponse(item);
    }

    public MenuItemResponse createMenuItem(MenuItemRequest request){

        Category category=categoryRepository.findById(request.getCategoryId()).orElseThrow(()->new ResourceNotFoundException("Category not found"));

        boolean exists=menuItemRepository.existsByNameAndCategory_Id(request.getName(),request.getCategoryId());

        if(exists){
            throw new ConflictException("Menu item name already exists in this category");
        }

        MenuItem item=new MenuItem();

        item.setName(request.getName());
        item.setPrice(request.getPrice());
        item.setAvailable(request.getAvailable());
        item.setCategory(category);

        MenuItem saved=menuItemRepository.save(item);

        return itemResponse(saved);
    }

    public MenuItemResponse updateMenuItem(Long id, MenuItemRequest request){

        MenuItem item=menuItemRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Menu item not found"));

        Category category=categoryRepository.findById(request.getCategoryId()).orElseThrow(()->new ResourceNotFoundException("Category not found"));

        boolean exists=menuItemRepository.existsByNameAndCategory_IdAndIdNot(request.getName(), request.getCategoryId(), id);

        if(exists){
            throw new ConflictException("Menu item name already exists in this category");
        }

        item.setName(request.getName());
        item.setPrice(request.getPrice());
        item.setAvailable(request.getAvailable());
        item.setCategory(category);

        MenuItem updatedItem=menuItemRepository.save(item);

        return itemResponse(updatedItem);
    }

    public void deleteMenuItem(Long id){

        MenuItem item=menuItemRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Menu item not found"));

        menuItemRepository.delete(item);
    }


    public List<MenuItemResponse> getMenuItemsByCategoryId(Long categoryId){

        if(!categoryRepository.existsById(categoryId)){
            throw new ResourceNotFoundException("Category not found");
        }

        return menuItemRepository.findByCategoryId(categoryId).stream().map(item->itemResponse(item)).toList();
    }

}
