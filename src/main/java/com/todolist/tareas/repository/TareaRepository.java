package com.todolist.tareas.repository;

import com.todolist.tareas.model.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface TareaRepository extends JpaRepository<Tarea, Long> {
    @Modifying
    @Transactional
    void deleteByEstado(String estado);
}
