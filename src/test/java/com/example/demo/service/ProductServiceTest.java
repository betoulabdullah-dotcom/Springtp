package com.example.demo.service;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    ProductRepository repository;

    @InjectMocks
    ProductService service;

    @Test
    void shouldReturnProducts() {

        Product p = new Product();
        p.setName("Laptop");

        when(repository.findAll())
                .thenReturn(List.of(p));

        List<Product> result =
                service.getAll();

        assertEquals(1, result.size());

        assertEquals(
                "Laptop",
                result.get(0).getName()
        );
    }
}
