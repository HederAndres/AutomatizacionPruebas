package com.example.productos.controller;

import com.example.productos.domain.Producto;
import com.example.productos.repository.ProductoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ProductoControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProductoRepository productoRepository;

    @BeforeEach
    void setUp() {
        productoRepository.deleteAll();
        productoRepository.save(new Producto("Impresora", BigDecimal.valueOf(600.0), 8));
    }

    @Test
    void testGetProductos() throws Exception {
        mockMvc.perform(get("/productos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("Impresora"));
    }

    @Test
    void testPostProducto() throws Exception {
        String nuevoProducto = """
            { "nombre": "Camara", "precio": 300.0, "stock": 5 }
        """;

        mockMvc.perform(post("/productos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(nuevoProducto))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nombre").value("Camara"));
    }

    @Test
    void testGetProductoPorId() throws Exception {
        Producto producto = productoRepository.findAll().get(0);

        mockMvc.perform(get("/productos/" + producto.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Impresora"));
    }

    @Test
    void testGetProductoNoExiste() throws Exception {
        mockMvc.perform(get("/productos/9999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testDeleteProducto() throws Exception {
        Producto producto = productoRepository.findAll().get(0);

        mockMvc.perform(delete("/productos/" + producto.getId()))
                .andExpect(status().isNoContent());
    }
}
