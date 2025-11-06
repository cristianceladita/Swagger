package com.semana7.swagger2.service.impl;

import com.semana7.swagger2.dao.CategoriaDao;
import com.semana7.swagger2.entity.CategoriaEntity;
import com.semana7.swagger2.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    @Autowired
    private CategoriaDao categoriaDao;

    @Override
    public List<CategoriaEntity> obtenerTodos() {
        return categoriaDao.findAll();
    }

    @Override
    public CategoriaEntity ObtenerCategoriaPorId(Long id) throws Exception {
        Optional<CategoriaEntity> categoriaEncontrada = categoriaDao.findById(id);
        if (categoriaEncontrada.isPresent()){
            return categoriaEncontrada.get();
        }else{
            throw new Exception("Error, no se encontró la categoria con el id "+id);
        }
    }

    @Override
    public CategoriaEntity crear(CategoriaEntity categoria) {

        return categoriaDao.save(categoria);
    }

    @Override
    public CategoriaEntity actualizar(Long id, CategoriaEntity categoria) throws Exception {
        Optional<CategoriaEntity> categoriaActualizada = categoriaDao.findById(id);
        if (categoriaActualizada.isPresent()){
            CategoriaEntity categoriaUpdate = categoriaActualizada.get();
            categoriaUpdate.setNombre(categoria.getNombre());
            categoriaUpdate.setEstado(categoria.getEstado());
            return categoriaDao.save(categoriaUpdate);
        }else {
            throw new Exception("Error, no se encontró la categoría con el id " +id);
        }
    }

    @Override
    public String eliminar(Long id) throws Exception {
        Optional<CategoriaEntity> categoriaEliminada = categoriaDao.findById(id);
        if (categoriaEliminada.isPresent()){
            CategoriaEntity categoria = categoriaEliminada.get();
            categoria.setEstado(0);
            return "Categoria Eliminada";
        }else {
            throw new Exception("La categoria con el id " +id + " No se encontró");
        }

    }
}
