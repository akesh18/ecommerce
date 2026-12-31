package com.example.ecommerce.service;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.ecommerce.model.CartItem;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.CartItemRepository;

@ExtendWith(MockitoExtension.class)
public class CartServiceTest {

    @Mock
    private CartItemRepository cartItemRepository;

    @InjectMocks
    private CartService cartService;

    @Test
    void testCalculateTotal() {
        Product p = new Product();
        p.setPrice(500.0);

        CartItem item = new CartItem(new User(), p, 2);

        when(cartItemRepository.findByUserId(1L)).thenReturn(List.of(item));

        double total = cartService.calculateTotal(1L);

        assertEquals(1000.0, total);
    }
}