package com.semana7.swagger2.service;

import com.semana7.swagger2.entity.AutorEntity;

import java.util.List;

public interface AutorService {
    List<AutorEntity> obtenerTodos();
    AutorEntity ObtenerAutorPorId(Long id) throws Exception;
    AutorEntity crear(AutorEntity autor);
    AutorEntity actualizar(Long id, AutorEntity autor) throws Exception;
    String eliminar(Long id) throws Exception;
}
