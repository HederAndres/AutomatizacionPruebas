package com.example.productos.service;

import com.example.productos.domain.Producto;
import com.example.productos.repository.ProductoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ProductoServiceTest {

    @Autowired
    private ProductoService productoService;

    @Autowired
    private ProductoRepository productoRepository;

    @BeforeEach
    void setUp() {
        productoRepository.deleteAll();
        productoService.crear("Laptop", BigDecimal.valueOf(2500.0), 10);
        productoService.crear("Mouse", BigDecimal.valueOf(50.0), 30);
    }

    @Test
    void testCrearProducto() {
        Producto producto = productoService.crear("Monitor", BigDecimal.valueOf(800.0), 5);

        assertNotNull(producto.getId());
        assertEquals("Monitor", producto.getNombre());
        assertEquals(5, producto.getStock());
    }

    @Test
    void testObtenerPorId() {
        Producto laptop = productoService.crear("Tablet", BigDecimal.valueOf(600.0), 7);
        Producto encontrado = productoService.obtenerPorId(laptop.getId());

        assertEquals("Tablet", encontrado.getNombre());
        assertEquals(
                BigDecimal.valueOf(600.0).stripTrailingZeros(),
                encontrado.getPrecio().stripTrailingZeros()
        );
        assertEquals(7, encontrado.getStock());
    }

    @Test
    void testObtenerPorIdNoExistente() {
        Long idInexistente = 999L;

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            productoService.obtenerPorId(idInexistente);
        });

        assertTrue(exception.getMessage().contains("Producto no encontrado"));
    }

    @Test
    void testListarProductos() {
        List<Producto> productos = productoService.listar();

        assertEquals(2, productos.size()); // Laptop y Mouse creados en setUp()
    }

    @Test
    void testEliminarProducto() {
        Producto producto = productoService.crear("Teclado", BigDecimal.valueOf(100.0), 15);
        Long id = producto.getId();

        productoService.eliminar(id);

        assertFalse(productoRepository.existsById(id));
    }
}
