package com.sebsol88.TodoApp.services;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sebsol88.TodoApp.model.Task;

/* Nuestra interfaz extiend de la clase JpaRepository y se debe
 * declarar que clase y que tipo es el did
 * Genera por nosotros los metodos sql para que no tengamos que crearlos nosotros
 */
public interface TaskRepository extends JpaRepository<Task,Long> {

}
