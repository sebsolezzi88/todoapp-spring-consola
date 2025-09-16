package com.sebsol88.TodoApp;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.sebsol88.TodoApp.model.Task;
import com.sebsol88.TodoApp.services.TaskService;

@SpringBootApplication
public class TodoAppApplication implements CommandLineRunner {

    private final TaskService service;

    public TodoAppApplication(TaskService service) {
        this.service = service;
    }

    public static void main(String[] args) {
        SpringApplication.run(TodoAppApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // El objeto Scanner se declara dentro del 'try'
        try (Scanner sc = new Scanner(System.in)) { 
            boolean run = true;
            while (run) {
                System.out.println("\n===== TODO APP =====");
                System.out.println("1. Agregar tarea");
                System.out.println("2. Listar tareas");
                System.out.println("3. Completar tarea");
                System.out.println("4. Eliminar tarea");
                System.out.println("0. Salir");
                System.out.print("Opción: ");

                // Se maneja la entrada con nextLine() para evitar problemas
                // con nextInt() y el salto de línea.
                String input = sc.nextLine(); 
                int opcion = -1;
                try {
                    opcion = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("Opción inválida. Por favor, ingrese un número.");
                    continue; // Continúa el bucle sin procesar el switch
                }
                
                switch (opcion) {
                    case 1 -> {
                        System.out.print("Descripción: ");
                        String desc = sc.nextLine();
                        service.agregar(desc);
                    }
                    case 2 -> {
                        System.out.println("-- Lista de tareas --");
                        List<Task> tasks = service.obtenerTasks();
                        for (Task t : tasks) {
                            System.out.println(t.getId() + ". " + t.getDescripcion() +
                                    (t.isCompletada() ? " ✅" : " ❌"));
                        }
                    }
                    case 3 -> {
                        System.out.print("ID a completar: ");
                        try {
                            Long id = sc.nextLong();
                            sc.nextLine(); // Consumir el salto de línea
                            service.completas(id);
                        } catch (java.util.InputMismatchException e) {
                            System.out.println("ID inválido. Por favor, ingrese un número.");
                            sc.nextLine(); // Consumir la entrada incorrecta
                        }
                    }
                    case 4 -> {
                        System.out.print("ID a eliminar: ");
                        try {
                            Long id = sc.nextLong();
                            sc.nextLine(); // Consumir el salto de línea
                            service.eliminar(id);
                        } catch (java.util.InputMismatchException e) {
                            System.out.println("ID inválido. Por favor, ingrese un número.");
                            sc.nextLine(); // Consumir la entrada incorrecta
                        }
                    }
                    case 0 -> {
                        System.out.println("Saliendo...");
                        run = false;
                    }
                    default -> System.out.println("Opción no válida. Intente de nuevo.");
                }
            }
        }
    }
}