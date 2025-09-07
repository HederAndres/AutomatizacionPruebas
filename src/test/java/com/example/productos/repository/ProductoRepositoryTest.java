package com.example.productos.repository;

import com.example.productos.domain.Producto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class ProductoRepositoryTest {

    @Autowired
    private ProductoRepository productoRepository;

    @BeforeEach
    void setUp() {
        productoRepository.deleteAll(); // Limpieza previa
        productoRepository.save(new Producto("Laptop", BigDecimal.valueOf(2500.0), 10));
        productoRepository.save(new Producto("Mouse", BigDecimal.valueOf(50.0), 30));
    }

    @Test
    void testGuardarProducto() {
        Producto nuevo = new Producto("Monitor", BigDecimal.valueOf(800.0), 5);

        Producto guardado = productoRepository.save(nuevo);

        assertNotNull(guardado.getId(), "El id debe generarse al persistir");
        assertEquals("Monitor", guardado.getNombre());
        assertEquals(0, BigDecimal.valueOf(800.0).compareTo(guardado.getPrecio()));
        assertEquals(5, guardado.getStock());
    }

    @Test
    void testBuscarPorId() {
        Producto teclado = new Producto("Teclado", BigDecimal.valueOf(120.0), 12);
        Producto guardado = productoRepository.save(teclado);

        Optional<Producto> encontrado = productoRepository.findById(guardado.getId());

        assertTrue(encontrado.isPresent());
        assertEquals("Teclado", encontrado.get().getNombre());
        assertEquals(0, BigDecimal.valueOf(120.0).compareTo(encontrado.get().getPrecio()));
        assertEquals(12, encontrado.get().getStock());
    }

    @Test
    void testEliminarProducto() {
        Producto webcam = new Producto("Webcam", BigDecimal.valueOf(75.0), 7);
        Producto guardado = productoRepository.save(webcam);
        Long id = guardado.getId();

        productoRepository.deleteById(id);

        assertFalse(productoRepository.findById(id).isPresent(), "El producto debe haber sido eliminado");
    }
}
