package com.example.bulkdata.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import com.example.bulkdata.dto.*;
import com.example.bulkdata.exception.ResourceNotFoundException;
import com.example.bulkdata.model.Product;
import com.example.bulkdata.repository.ProductRepository;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock ProductRepository repository;
    @InjectMocks ProductService service;

    @Test
    void createsAllAndTrimsNames() {
        when(repository.saveAll(anyList())).thenAnswer(i -> i.getArgument(0));
        var result = service.createAll(List.of(new ProductRequest(" Pen ", BigDecimal.TEN, 5)));
        assertEquals("Pen", result.get(0).name());
    }

    @Test
    void updatesExistingProduct() {
        Product product = new Product("Old", BigDecimal.ONE, 1);
        ReflectionTestUtils.setField(product, "id", 1L);
        when(repository.findAllById(List.of(1L))).thenReturn(List.of(product));
        var result = service.updateAll(List.of(new ProductUpdate(1L, "New", BigDecimal.TEN, 2)));
        assertEquals("New", result.get(0).name());
    }

    @Test
    void deleteFailsForMissingId() {
        when(repository.findAllById(List.of(9L))).thenReturn(List.of());
        assertThrows(ResourceNotFoundException.class, () -> service.deleteAll(List.of(9L)));
        verify(repository, never()).deleteAllByIdInBatch(any());
    }

    @Test
    void rejectsDuplicateIds() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteAll(List.of(1L, 1L)));
        verifyNoInteractions(repository);
    }

    @Test
    void rejectsTooLargePage() {
        assertThrows(IllegalArgumentException.class, () -> service.findAll(0, 1001));
        verifyNoInteractions(repository);
    }
}