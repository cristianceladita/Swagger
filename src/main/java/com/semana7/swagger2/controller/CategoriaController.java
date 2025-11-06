package com.semana7.swagger2.controller;

import com.semana7.swagger2.entity.AutorEntity;
import com.semana7.swagger2.entity.CategoriaEntity;
import com.semana7.swagger2.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/categoria")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    public List<CategoriaEntity> listarTodos(){
        return categoriaService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaEntity> obtenerUno(@PathVariable Long id) throws Exception {
        CategoriaEntity categoria = categoriaService.ObtenerCategoriaPorId(id);
        return ResponseEntity.ok(categoria);
    }

    @PostMapping
    public ResponseEntity<CategoriaEntity> crear(@RequestBody CategoriaEntity categoria){
        CategoriaEntity categoriaCreada = categoriaService.crear(categoria);
        return new ResponseEntity<>(categoriaCreada, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaEntity> actualizar(@PathVariable Long id, @RequestBody CategoriaEntity categoria) throws Exception {
        CategoriaEntity categoriaActualizada = categoriaService.actualizar(id, categoria);
        if (categoria != null){
            return ResponseEntity.ok(categoriaActualizada);
        }else {
            return ResponseEntity.internalServerError().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) throws Exception {
        String categoriaEliminar = categoriaService.eliminar(id);
        if (categoriaEliminar != null){
            return ResponseEntity.ok("Eliminado");
        }else {
            return ResponseEntity.internalServerError().build();
        }
    }

}
