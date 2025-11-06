package com.semana7.swagger2.service;

import com.semana7.swagger2.entity.AutorEntity;
import com.semana7.swagger2.entity.LibroEntity;

import java.util.List;

public interface LibroService {
    List<LibroEntity> obtenerTodos();
    LibroEntity ObtenerLibroPorId(Long id) throws Exception;
    LibroEntity crear(LibroEntity libro);
    LibroEntity actualizar(Long id, LibroEntity libro) throws Exception;
    String eliminar(Long id) throws Exception;
}
