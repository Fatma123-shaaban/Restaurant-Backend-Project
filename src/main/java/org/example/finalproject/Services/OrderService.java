package org.example.finalproject.Services;

import lombok.RequiredArgsConstructor;
import org.example.finalproject.Dto.request.OrderItemRequest;
import org.example.finalproject.Dto.request.OrderStatusRequest;
import org.example.finalproject.Dto.response.OrderItemResponse;
import org.example.finalproject.Dto.response.OrderItemsResponse;
import org.example.finalproject.Dto.response.OrderResponse;
import org.example.finalproject.models.MenuItem;
import org.example.finalproject.models.Order;
import org.example.finalproject.models.OrderItem;
import org.example.finalproject.models.OrderStatus;
import org.example.finalproject.exeption.ConflictException;
import org.example.finalproject.exeption.ResourceNotFoundException;
import org.example.finalproject.Repository.MenuItemRepository;
import org.example.finalproject.Repository.OrderItemRepository;
import org.example.finalproject.Repository.OrderRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final MenuItemRepository menuItemRepository;

    @Transactional(readOnly=true)
    public OrderItemsResponse getOrderItems(Long orderId){

        orderRepository.findById(orderId).orElseThrow(()->new ResourceNotFoundException("Order not found"));

        List<OrderItem> orderItems=orderItemRepository.findByOrderId(orderId);

        List<OrderItemResponse> items=orderItems.stream().map(item->new OrderItemResponse(item.getMenuItem().getId(), item.getMenuItem().getName(), item.getQuantity(), item.getMenuItem().getPrice(), item.getMenuItem().getPrice()*item.getQuantity())).toList();

        int totalPrice=items.stream().mapToInt(item->item.getSubtotal()).sum();

        return new OrderItemsResponse(items,totalPrice);
    }


    public OrderResponse getOrderById(Long id){

        Order order=orderRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Order not found"));

        return new OrderResponse(order.getId(), order.getTableNumber(), order.getOrderedAt(), order.getStatus().name());
    }
    @Transactional
    public void addItemToOrder(Long orderId, OrderItemRequest request){

        Order order=orderRepository.findById(orderId).orElseThrow(()->new ResourceNotFoundException("Order not found"));

        if(order.getStatus()==OrderStatus.SERVED){
            throw new ConflictException("Cannot add items to a served order");
        }

        MenuItem menuItem=menuItemRepository.findById(request.getMenuItemId()).orElseThrow(()->new ResourceNotFoundException("Menu item not found"));

        if(!menuItem.getAvailable()){
            throw new ConflictException("This menu item is not available");
        }

        OrderItem orderItem=new OrderItem();
        orderItem.setOrder(order);
        orderItem.setMenuItem(menuItem);
        orderItem.setQuantity(request.getQuantity());


        orderItemRepository.save(orderItem);
    }


    @Transactional
    public void updateOrderStatus(Long orderId, OrderStatusRequest request){

        Order order=orderRepository.findById(orderId).orElseThrow(()->new ResourceNotFoundException("Order not found"));

        OrderStatus currentStatus=order.getStatus();
        OrderStatus newStatus=request.getStatus();

        if(currentStatus==null){
            throw new ConflictException("Current order status is missing");
        }

        boolean validTransition=(currentStatus==OrderStatus.NEW && newStatus==OrderStatus.PREPARING) || (currentStatus==OrderStatus.PREPARING && newStatus==OrderStatus.SERVED);

        if(!validTransition){
            throw new ConflictException("Invalid status transition.    Allowed: NEW -> PREPARING -> SERVED");
        }

        order.setStatus(newStatus);
        orderRepository.save(order);
    }

    public void deleteOrder(Long id){

        Order order=orderRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Order not found"));

        orderRepository.delete(order);
    }
}