package com.padre.api_tienda.service;

import com.padre.api_tienda.dto.ClienteDTO;

import java.util.List;

public interface ClienteService {
    
    ClienteDTO crearCliente(ClienteDTO clienteDTO);
    
    ClienteDTO actualizarCliente(Long id, ClienteDTO clienteDTO);
    
    void eliminarCliente(Long id);
    
    ClienteDTO obtenerClientePorId(Long id);
    
    List<ClienteDTO> obtenerTodosClientes();
    
    ClienteDTO obtenerClientePorEmail(String email);
    
    List<ClienteDTO> buscarClientesPorNombre(String nombre);
}
