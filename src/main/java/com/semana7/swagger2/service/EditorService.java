package com.semana7.swagger2.service;

import com.semana7.swagger2.entity.AutorEntity;
import com.semana7.swagger2.entity.EditorEntity;

import java.util.List;

public interface EditorService {
    List<EditorEntity> obtenerTodos();
    EditorEntity ObtenerEditorPorId(Long id) throws Exception;
    EditorEntity crear(EditorEntity editor);
    EditorEntity actualizar(Long id, EditorEntity editor) throws Exception;
    String eliminar(Long id) throws Exception;
}
