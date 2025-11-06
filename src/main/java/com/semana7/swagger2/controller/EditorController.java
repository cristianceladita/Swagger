package com.semana7.swagger2.controller;

import com.semana7.swagger2.entity.EditorEntity;
import com.semana7.swagger2.service.EditorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/editor")
public class EditorController {

    @Autowired
    private EditorService editorService;

    @GetMapping
    public List<EditorEntity> listarTodos(){
        return editorService.obtenerTodos();
    }
    @GetMapping("/{id}")
    public ResponseEntity<EditorEntity> obtenerUno(@PathVariable Long id) throws Exception {
        EditorEntity editorEncontrado = editorService.ObtenerEditorPorId(id);
        return ResponseEntity.ok(editorEncontrado);
    }
    @PostMapping
    public ResponseEntity<EditorEntity> crear(@RequestBody EditorEntity editor){
        EditorEntity editorCreado = editorService.crear(editor);
        return new ResponseEntity<>(editorCreado, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EditorEntity> actualizar(@PathVariable Long id, @RequestBody EditorEntity editor) throws Exception {
        EditorEntity editorEncontrado = editorService.ObtenerEditorPorId(id);
        if (editor != null){
            return ResponseEntity.ok(editorEncontrado);
        }else {
            return ResponseEntity.internalServerError().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> Eliminar(@PathVariable Long id) throws Exception {
        String editorEliminado = editorService.eliminar(id);
        if (editorEliminado != null){
            return ResponseEntity.ok("Eliminado");
        }else {
            return ResponseEntity.internalServerError().build();
        }
    }
}
