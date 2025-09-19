package com.example.order.repository;

import com.example.order.model.OrderLineItems;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderLineItemRepository extends JpaRepository<OrderLineItems,Integer> {
}
