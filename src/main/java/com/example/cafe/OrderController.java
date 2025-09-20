package com.example.cafe;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    // CREATE
    @PostMapping("/form")
    public OrderItem createOrder(
            @RequestParam String itemName,
            @RequestParam int quantity,
            @RequestParam double total
    ) {
        OrderItem order = new OrderItem();
        order.setItemName(itemName);
        order.setQuantity(quantity);
        order.setTotal(total);
        
        return orderRepository.save(order); 
    }


    
    @GetMapping("/all")
    public List<OrderItem> getAllOrders() {
        return orderRepository.findAll(); 
    }


    @PutMapping("/update/{id}")
    public OrderItem updateOrder(
            @PathVariable Long id,
            @RequestParam(required = false) String itemName,
            @RequestParam(required = false) Integer quantity,
            @RequestParam(required = false) Double total
    ) {
        Optional<OrderItem> optionalOrder = orderRepository.findById(id);
        if(optionalOrder.isPresent()) {
            OrderItem order = optionalOrder.get();
            if(itemName != null) order.setItemName(itemName);
            if(quantity != null) order.setQuantity(quantity);
            if(total != null) order.setTotal(total);
            return orderRepository.save(order);
        } else {
            throw new RuntimeException("Order not found with id: " + id);
        }
    }


    @DeleteMapping("/delete/{id}")
    public String deleteOrder(@PathVariable Long id) {
        if(orderRepository.existsById(id)) {
            orderRepository.deleteById(id);
            return "Order deleted successfully with id: " + id;
        } else {
            return "Order not found with id: " + id;
 }
}
}