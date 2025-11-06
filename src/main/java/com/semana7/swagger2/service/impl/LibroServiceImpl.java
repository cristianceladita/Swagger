package com.semana7.swagger2.service.impl;

import com.semana7.swagger2.dao.LibroDao;
import com.semana7.swagger2.entity.LibroEntity;
import com.semana7.swagger2.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroServiceImpl implements LibroService {

    @Autowired
    private LibroDao libroDao;

    @Override
    public List<LibroEntity> obtenerTodos() {
        return libroDao.findAll();
    }

    @Override
    public LibroEntity ObtenerLibroPorId(Long id) throws Exception {
        Optional<LibroEntity> libroEncontrado = libroDao.findById(id);
        if (libroEncontrado.isPresent()){
            return libroEncontrado.get();
        }else {
            throw new Exception("Error, no existe");
        }
    }

    @Override
    public LibroEntity crear(LibroEntity libro) {

        return libroDao.save(libro);
    }

    @Override
    public LibroEntity actualizar(Long id, LibroEntity libro) throws Exception {
        Optional<LibroEntity> libroEncontrado = libroDao.findById(id);
        if (libroEncontrado.isPresent()){
            LibroEntity libroUpdate = libroEncontrado.get();
            libroUpdate.setTitulo(libro.getTitulo());
            libroUpdate.setEstado(libro.getEstado());
            libroUpdate.setEditor(libro.getEditor());
            libroUpdate.setCategorias(libro.getCategorias());
            libroUpdate.setAutores(libro.getAutores());
            return libroDao.save(libroUpdate);
        }else {
            throw new Exception("Error, No existe el id");
        }
    }

    @Override
    public String eliminar(Long id) throws Exception {
        Optional<LibroEntity> libroEliminado = libroDao.findById(id);
        if (libroEliminado.isPresent()){
            LibroEntity libro = libroEliminado.get();
            libro.setEstado(0);
            return "Eliminado";
        }else {
            throw new Exception("id no encontrado");
        }
    }
}
