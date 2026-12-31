package com.example.ecommerce.service;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.ecommerce.model.Order;
import com.example.ecommerce.repository.OrderRepository;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private OrderService orderService;

    @Test
    void testGetOrderHistory() {
        Order order = new Order();
        order.setStatus("PLACED");

        when(orderRepository.findByUserId(1L)).thenReturn(List.of(order));

        List<Order> result = orderService.getOrderHistory(1L);

        assertEquals(1, result.size());
    }
}