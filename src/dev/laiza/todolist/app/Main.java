package dev.laiza.todolist.app;

import dev.laiza.todolist.service.taskService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        taskService service = new taskService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n1 - Adicionar tarefa");
            System.out.println("2 - Listar tarefas");
            System.out.println("3 - Concluir tarefa");
            System.out.println("0 - Sair");

            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    System.out.print("Título: ");
                    String title = scanner.nextLine();
                    service.addTask(title);
                    break;

                case 2:
                    service.listTasks();
                    break;

                case 3:
                    System.out.print("ID da tarefa: ");
                    int id = scanner.nextInt();
                    service.markAsDone(id);
                    break;

                case 0:
                    System.out.println("Saindo...");
                    return;
            }
        }
    }
}