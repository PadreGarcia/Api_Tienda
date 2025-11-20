package com.padre.api_tienda.service;

import com.padre.api_tienda.dto.ProductoDTO;

import java.util.List;

public interface ProductoService {
    
    ProductoDTO crearProducto(ProductoDTO productoDTO);
    
    ProductoDTO actualizarProducto(Long id, ProductoDTO productoDTO);
    
    void eliminarProducto(Long id);
    
    ProductoDTO obtenerProductoPorId(Long id);
    
    List<ProductoDTO> obtenerTodosProductos();
    
    List<ProductoDTO> buscarProductosPorNombre(String nombre);
    
    List<ProductoDTO> obtenerProductosPorCategoria(String categoria);
}
