package com.todolist.tareas.service;

import com.todolist.tareas.model.Tarea;
import com.todolist.tareas.repository.TareaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TareaService {

    @Autowired
    private TareaRepository repo;

    // LISTAR
    public List<Tarea> listar() {
        return repo.findAll();
    }

    // AGREGAR
    public Tarea guardar(Tarea t) {
        t.setEstado("PENDIENTE");
        t.setFechaCreacion(LocalDate.now());
        return repo.save(t);
    }

    // ACTUALIZAR
    public Tarea actualizar(Long id, Tarea t) {
        Tarea existente = repo.findById(id).orElse(null);

        if (existente != null) {
            existente.setTitulo(t.getTitulo());
            existente.setDescripcion(t.getDescripcion());
            existente.setEstado(t.getEstado());
            existente.setFechaLimite(t.getFechaLimite());

            return repo.save(existente);
        }

        return null;
    }

    // ELIMINAR
    public void eliminar(Long id) {
        repo.deleteById(id);
    }

    // BUSCAR POR ID
    public Tarea buscarPorId(Long id) {
        return repo.findById(id).orElse(null);
    }

    // ELIMINAR TODAS LAS TAREAS
    public void eliminarTodas() {
        repo.deleteAll();
    }

    // ELIMINAR SOLO COMPLETADAS
    public void eliminarCompletadas() {
        repo.deleteByEstado("COMPLETADA");
    }
}
