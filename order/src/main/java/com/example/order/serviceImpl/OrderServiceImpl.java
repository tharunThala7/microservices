package com.example.order.serviceImpl;

import com.example.order.client.ProductClient;
import com.example.order.client.UserService;
import com.example.order.dto.OrderDto;
import com.example.order.model.Order;
import com.example.order.model.OrderLineItems;
import com.example.order.model.Product;
import com.example.order.model.User;
import com.example.order.repository.OrderLineItemRepository;
import com.example.order.repository.OrderRepository;
import com.example.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    private final OrderLineItemRepository orderLineItemRepository;

    private final UserService userService;

    private final ProductClient productClient;


    @Override
    public OrderDto createOrder(OrderDto orderDto) {
        ResponseEntity<User> userById = userService.getUserById(orderDto.getUserId());
        User user = null;
        if(userById != null){
            user = userById.getBody();
        }
        if(user == null){
            throw new RuntimeException("user not found");
        }

        Double totalAmount = 0.0;

        for(Product product: orderDto.getProducts()){
            ResponseEntity<Product> productById = productClient.getProductById(product.getId());
            Product body = productById.getBody();
            if(product.getQuantity() <= body.getQuantity()){
                product.setQuantity(product.getQuantity() - body.getQuantity());
                productClient.updateProduct(product, product.getId());
                totalAmount+= product.getPrice();
            }else{
                throw new RuntimeException("quantity not found");
            }
        }

        Order order = new Order();
        order.setUserId(order.getUserId());
        order.setTotalAmount(totalAmount);
        orderRepository.save(order);

        List<OrderLineItems> orderLineItems = new ArrayList<>();
        for(Product product : orderDto.getProducts()){
            OrderLineItems orderLineItems1 = new OrderLineItems();
            orderLineItems1.setOrderId(order.getId());
            orderLineItems1.setUserId(order.getUserId());
            orderLineItems1.setProductId(product.getId());
            orderLineItems1.setQuantity(product.getQuantity());
            orderLineItems1.setPrice(product.getPrice());
            orderLineItems.add(orderLineItems1);
        }

        orderLineItemRepository.saveAll(orderLineItems);
        return OrderDto.builder()
                .id(order.getId())
                .userId(order.getUserId())
                .message("order created successfully")
                .build();
    }
}
