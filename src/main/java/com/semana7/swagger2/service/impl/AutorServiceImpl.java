package com.semana7.swagger2.service.impl;

import com.semana7.swagger2.dao.AutorDao;
import com.semana7.swagger2.entity.AutorEntity;
import com.semana7.swagger2.service.AutorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AutorServiceImpl implements AutorService {


    @Autowired
    private AutorDao autorDao;

    @Override
    public List<AutorEntity> obtenerTodos() {
        return autorDao.findAll();
    }

    @Override
    public AutorEntity ObtenerAutorPorId(Long id) throws Exception {
        Optional<AutorEntity> autor = autorDao.findById(id);
        if (autor.isPresent()){
            return autor.get();
        }else {
            throw new Exception("Error, no existe el autor " +id);
        }
    }

    @Override
    public AutorEntity crear(AutorEntity autor) {
        return autorDao.save(autor);
    }

    @Override
    public AutorEntity actualizar(Long id, AutorEntity autor) throws Exception {
        Optional<AutorEntity> autorEncontrado = autorDao.findById(id);
        if (autorEncontrado.isPresent()){
            AutorEntity autorUpdate = autorEncontrado.get();
            autorUpdate.setNombre(autor.getNombre());
            autorUpdate.setEstado(autor.getEstado());
            return autorDao.save(autorUpdate);
        }else {
            throw new Exception("No se puede actualizar, el autor no existe ");
        }
    }

    @Override
    public String eliminar(Long id) throws Exception {

        Optional<AutorEntity> autorEncontrado = autorDao.findById(id);
        if (autorEncontrado.isPresent()){
            AutorEntity autorEliminado = autorEncontrado.get();
            autorEliminado.setEstado(0);
            return "Autor Eliminado";
        }else {
            throw new Exception("No se logro eliminar, autor no existe ");
        }
    }
}
