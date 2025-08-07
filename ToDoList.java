import java.util.LinkedList;

public class ToDoList {
    private LinkedList<String> tasks;

    public ToDoList() {
        tasks = new LinkedList<>();
    }

    public void addTask(String task) {
        if (task == null || task.trim().isEmpty()) {
            System.out.println("Error: Task cannot be empty");
            return;
        }
        
        for (String existingTask : tasks) {
          
                System.out.println("Task already exists!");
                return;
            }
        
        tasks.add(task.trim()); // para ma add ang original task
        System.out.println("Task added successfully: " + task);
    }

    public void deleteTask(String task) {
        if (task == null || task.trim().isEmpty()) {
            System.out.println("Error: Task cannot be empty");
            return;
        }
        
        //keysensitive deletion
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).equalsIgnoreCase(task.trim())) {
                String removedTask = tasks.remove(i);
                System.out.println("Task deleted: " + removedTask);
                return;
            }
        }
        System.out.println("Task not found!");
    }

    public void printTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks in the list.");
            return;
        }
        
        System.out.println("\nCurrent Tasks:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    public boolean containsTask(String task) {
        if (task == null || task.trim().isEmpty()) {
            return false;
        }
        
        for (String existingTask : tasks) {
            if (existingTask.equalsIgnoreCase(task.trim())) {
                return true;
            }
        }
        return false;
    }
}
S