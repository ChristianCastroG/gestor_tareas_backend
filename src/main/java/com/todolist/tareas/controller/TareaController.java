package com.todolist.tareas.controller;

import com.todolist.tareas.model.Tarea;
import com.todolist.tareas.service.TareaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/tareas")
public class TareaController {

    @Autowired
    private TareaService service;

    // GET → listar tareas
    @GetMapping
    public List<Tarea> listar() {
        return service.listar();
    }

    // POST → crear tarea
    @PostMapping
    public Tarea guardar(@RequestBody Tarea t) {
        return service.guardar(t);
    }

    // PUT → actualizar tarea
    @PutMapping("/{id}")
    public Tarea actualizar(@PathVariable Long id, @RequestBody Tarea t) {
        return service.actualizar(id, t);
    }

    // DELETE → eliminar tarea
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // DELETE → eliminar todas las tareas
    @DeleteMapping
    public ResponseEntity<Void> eliminarTodas() {
        service.eliminarTodas();
        return ResponseEntity.noContent().build();
    }

    // DELETE → eliminar tareas completadas
    @DeleteMapping("/completed")
    public ResponseEntity<Void> eliminarCompletadas() {
        service.eliminarCompletadas();
        return ResponseEntity.noContent().build();
    }
}
