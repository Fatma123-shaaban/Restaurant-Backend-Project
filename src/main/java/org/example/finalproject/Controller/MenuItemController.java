package org.example.finalproject.Controller;

import jakarta.validation.Valid;

import lombok.AllArgsConstructor;

import org.example.finalproject.Dto.request.MenuItemRequest;
import org.example.finalproject.Dto.response.MenuItemResponse;
import org.example.finalproject.Services.MenuItemService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu-items")
@AllArgsConstructor
public class MenuItemController {

    private final MenuItemService menuItemService;


    @GetMapping
    public ResponseEntity<List<MenuItemResponse>> getAllMenuItems(){

        return ResponseEntity.ok(menuItemService.getAllMenuItems());
    }


    @GetMapping("/{id}")
    public ResponseEntity<MenuItemResponse> getMenuItemById(@PathVariable Long id){

        return ResponseEntity.ok(menuItemService.getMenuItemById(id));
    }

    @PostMapping
    public ResponseEntity<MenuItemResponse> createMenuItem(@Valid @RequestBody MenuItemRequest request){

        return ResponseEntity.status(HttpStatus.CREATED).body(menuItemService.createMenuItem(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MenuItemResponse> updateMenuItem(@PathVariable Long id,@Valid MenuItemRequest request){

        return ResponseEntity.ok(menuItemService.updateMenuItem(id,request));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMenuItem(@PathVariable Long id){

        menuItemService.deleteMenuItem(id);

        return ResponseEntity.noContent().build();
    }
}