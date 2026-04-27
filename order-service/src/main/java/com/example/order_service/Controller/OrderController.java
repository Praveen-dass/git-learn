package com.example.order_service.Controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import com.example.order_service.Dto.OrderResponsedto;
import com.example.order_service.Dto.ProductDto;
import com.example.order_service.Entity.Order;
import com.example.order_service.Repository.OrderRepo;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderRepo orderRepo;
    
    @Autowired
    private WebClient.Builder wBuilder;

   
     @PostMapping("/placeorder")
public Mono<ResponseEntity<OrderResponsedto>> placeorder(@RequestBody Order order) {

    return wBuilder.build()
            .get()
            .uri("http://PRODUCT-SERVICE/products/{id}", order.getPrid())
            .retrieve()
            .bodyToMono(ProductDto.class)
            .map(product -> {

                
                Order savedOrder = orderRepo.save(order);
                OrderResponsedto response = new OrderResponsedto();
                response.setOrderid(savedOrder.getId());
                response.setQuantity(savedOrder.getQuantity());
                response.setProductname(product.getName());
                response.setProductprice(product.getPrice());
                response.setTotalprice(savedOrder.getQuantity() * product.getPrice());
                
                return ResponseEntity.ok(response);
            });
}



    
    @GetMapping
    public List<Order> getall() {
        return orderRepo.findAll();
    }


    @PutMapping("/{id}")
    public ResponseEntity<Order> updateOrder(@PathVariable Long id, @RequestBody Order updatedOrder) {

        Order order = orderRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id " + id));

        order.setPrid(updatedOrder.getPrid());
        order.setQuantity(updatedOrder.getQuantity());

        Order savedOrder = orderRepo.save(order);

        return ResponseEntity.ok(savedOrder);
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOrder(@PathVariable Long id) {

        Order order = orderRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id " + id));

        orderRepo.delete(order);

        return ResponseEntity.ok("Order deleted successfully");
    }
}