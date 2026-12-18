package org.example.finalproject.Controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.finalproject.Dto.request.OrderItemRequest;
import org.example.finalproject.Dto.request.OrderStatusRequest;
import org.example.finalproject.Dto.response.OrderItemsResponse;
import org.example.finalproject.Dto.response.OrderResponse;
import org.example.finalproject.models.Order;
import org.example.finalproject.Repository.OrderRepository;
import org.example.finalproject.Services.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@AllArgsConstructor
public class OrderController {
    private final OrderService orderService;
    private final OrderRepository orderRepository;

    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrderById(@PathVariable Long id){

        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        return orderRepository.save(order);
    }

    @GetMapping("/{id}/items")
    public ResponseEntity<OrderItemsResponse> getOrderItems(@PathVariable Long id){

        return ResponseEntity.ok(orderService.getOrderItems(id));
    }

    @PostMapping("/{id}/items")
    public ResponseEntity<Void> addItemToOrder(@PathVariable Long id, @Valid @RequestBody OrderItemRequest request){

        orderService.addItemToOrder(id,request);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }




    @PutMapping("/{id}/status")
    public ResponseEntity<Void> updateOrderStatus(@PathVariable Long id, @Valid @RequestBody OrderStatusRequest request){

        orderService.updateOrderStatus(id, request);

        return ResponseEntity.ok().build();
    }


}