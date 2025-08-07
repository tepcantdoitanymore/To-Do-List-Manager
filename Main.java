import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ToDoList toDoList = new ToDoList();
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\nTo-Do List Manager");
            System.out.println("1. Add Task");
            System.out.println("2. Delete Task");
            System.out.println("3. View Tasks");
            System.out.println("4. Search Task");
            System.out.println("5. Exit");
            System.out.print("Select option: ");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        System.out.print("Enter task name: ");
                        toDoList.addTask(scanner.nextLine());
                        break;
                    case 2:
                        System.out.print("Enter task to delete: ");
                        toDoList.deleteTask(scanner.nextLine());
                        break;
                    case 3:
                        toDoList.printTasks();
                        break;
                    case 4:
                        System.out.print("Enter task to search: ");
                        boolean found = toDoList.containsTask(scanner.nextLine());
                        System.out.println(found ? "Task exists!" : "Task not found!");
                        break;
                    case 5:
                        System.out.println("Exiting...");
                        System.out.println("Complete!");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }
}
