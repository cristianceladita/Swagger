package com.semana7.swagger2.service.impl;

import com.semana7.swagger2.dao.EditorDao;
import com.semana7.swagger2.entity.EditorEntity;
import com.semana7.swagger2.service.EditorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EditorServiceImpl implements EditorService {

    @Autowired
    private EditorDao editorDao;

    @Override
    public List<EditorEntity> obtenerTodos() {
        return editorDao.findAll();
    }

    @Override
    public EditorEntity ObtenerEditorPorId(Long id) throws Exception {
        Optional<EditorEntity> editorEncontrado = editorDao.findById(id);
        if (editorEncontrado.isPresent()){
            return editorEncontrado.get();
        }else {
            throw new Exception("Erros, no se encontró el editor con el id " +id);
        }
    }

    @Override
    public EditorEntity crear(EditorEntity autor) {
        return editorDao.save(autor);
    }

    @Override
    public EditorEntity actualizar(Long id, EditorEntity editor) throws Exception {
        Optional<EditorEntity> editorEncontrado = editorDao.findById(id);
        if (editorEncontrado.isPresent()){
            EditorEntity editorUpdate = editorEncontrado.get();
            editorUpdate.setNombre(editor.getNombre());
            editorUpdate.setEstado(editor.getEstado());
            return editorDao.save(editorUpdate);
        }else {
            throw new Exception("Error, no existe el editor con el id " +id);
        }
    }

    @Override
    public String eliminar(Long id) throws Exception {
        Optional<EditorEntity> editorEncontrado = editorDao.findById(id);
        if (editorEncontrado.isPresent()){
            EditorEntity editorEliminado = editorEncontrado.get();
            editorEliminado.setEstado(0);
            return "Editor eliminado";
        }else {
            throw new Exception("Error, no se encontró el editor con el id " +id);
        }
    }
}
