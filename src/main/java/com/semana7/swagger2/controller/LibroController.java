package com.semana7.swagger2.controller;

import com.semana7.swagger2.entity.LibroEntity;
import com.semana7.swagger2.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/libro")
public class LibroController {

    @Autowired
    private LibroService libroService;

    @GetMapping
    public List<LibroEntity> mostrarTodos(){
        return libroService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<LibroEntity> obtenerUno(@PathVariable Long id) throws Exception {
        LibroEntity libroEncontrado = libroService.ObtenerLibroPorId(id);
        return ResponseEntity.ok(libroEncontrado);
    }

    @PostMapping
    public ResponseEntity<LibroEntity> crear(@RequestBody LibroEntity libro){
        LibroEntity libroCreado = libroService.crear(libro);
        return new ResponseEntity<>(libroCreado, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LibroEntity> actualizar(@PathVariable Long id, @RequestBody LibroEntity libro) throws Exception {
        LibroEntity libroEncontrado = libroService.actualizar(id, libro);
        if (libro != null){
            return ResponseEntity.ok(libroEncontrado);
        }else {
            return ResponseEntity.internalServerError().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) throws Exception {
        String libroEliminado = libroService.eliminar(id);
        if (libroEliminado != null){
            return ResponseEntity.ok("Eliminado");
        }else {
            return ResponseEntity.internalServerError().build();
        }
    }


}
