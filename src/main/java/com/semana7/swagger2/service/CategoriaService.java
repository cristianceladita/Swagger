package com.semana7.swagger2.service;

import com.semana7.swagger2.entity.AutorEntity;
import com.semana7.swagger2.entity.CategoriaEntity;

import java.util.List;

public interface CategoriaService {
    List<CategoriaEntity> obtenerTodos();
    CategoriaEntity ObtenerCategoriaPorId(Long id) throws Exception;
    CategoriaEntity crear(CategoriaEntity categoria);
    CategoriaEntity actualizar(Long id, CategoriaEntity categoria) throws Exception;
    String eliminar(Long id) throws Exception;
}
