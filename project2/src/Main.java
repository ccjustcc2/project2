//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;

public class Main {

    static Scanner input = new Scanner(System.in);
    static ArrayList<Task> taskList = new ArrayList<>();

    public static void main(String[] args) {

        while (true) {

            displayMenu();

            try {

                int menuSelection = input.nextInt();
                input.nextLine();

                if (menuSelection == 1) {
                    addATask();
                } else if (menuSelection == 2) {
                    removeTask();
                } else if (menuSelection == 3) {
                    updateTask();
                } else if (menuSelection == 4) {
                    displayAllTasks();
                } else if (menuSelection == 5) {
                    displayTasksByPriority();
                } else if (menuSelection == 0) {
                    exitProgram();
                } else {
                    System.out.println("Invalid option.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                input.nextLine();
            } catch (Exception e) {
                System.out.println("An unexpected error occurred.");
            }

        }
    }

    static void addATask() {

        try {

            System.out.println("Enter task title:");
            String title = input.nextLine();

            System.out.println("Enter task description:");
            String description = input.nextLine();

            int priority;

            while (true) {
                System.out.println("Enter priority (0-5):");
                priority = input.nextInt();
                input.nextLine();

                if (priority >= 0 && priority <= 5) {
                    break;
                } else {
                    System.out.println("Priority must be between 0 and 5.");
                }
            }

            Task task = new Task(title, description, priority);
            taskList.add(task);

            System.out.println("Task added.");

        } catch (InputMismatchException e) {
            System.out.println("Invalid input.");
            input.nextLine();
        }
    }

    static void removeTask() {

        try {

            displayAllTasks();

            System.out.println("Enter task number to remove:");
            int index = input.nextInt();
            input.nextLine();

            taskList.remove(index);

            System.out.println("Task removed.");

        } catch (IndexOutOfBoundsException e) {
            System.out.println("Invalid task number.");
        } catch (InputMismatchException e) {
            System.out.println("Invalid input.");
            input.nextLine();
        }

    }

    static void updateTask() {

        try {

            displayAllTasks();

            System.out.println("Enter task number to update:");
            int index = input.nextInt();
            input.nextLine();

            System.out.println("Enter new title:");
            String title = input.nextLine();

            System.out.println("Enter new description:");
            String description = input.nextLine();

            System.out.println("Enter new priority (0-5):");
            int priority = input.nextInt();
            input.nextLine();

            Task task = taskList.get(index);

            task.setTitle(title);
            task.setDescription(description);
            task.setPriority(priority);

            System.out.println("Task updated.");

        } catch (Exception e) {
            System.out.println("Error updating task.");
            input.nextLine();
        }

    }

    static void displayAllTasks() {

        if (taskList.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        for (int i = 0; i < taskList.size(); i++) {
            System.out.println(i + ": " + taskList.get(i));
        }
    }

    static void displayTasksByPriority() {

        try {

            System.out.println("Enter priority to filter (0-5):");
            int p = input.nextInt();
            input.nextLine();

            boolean found = false;

            for (Task t : taskList) {
                if (t.getPriority() == p) {
                    System.out.println(t);
                    found = true;
                }
            }

            if (!found) {
                System.out.println("No tasks with that priority.");
            }

        } catch (InputMismatchException e) {
            System.out.println("nah");
            input.nextLine();
        }

    }

    static void exitProgram() {
        System.out.println("bye");
        System.exit(0);
    }

    static void displayMenu() {

        System.out.println("""
                
        Please choose an option:
        (1) Add a task
        (2) Remove a task
        (3) Update a task
        (4) List all tasks
        (5) List tasks by priority
        (0) Exit
        """);

    }
}


class Task {


    private String title;
    private String description;
    private int priority;
    static Scanner input = new Scanner(System.in);
    static ArrayList<Task> taskList = new ArrayList<Task>();

    public Task(String title, String description, int priority) {
        this.title = title;
        this.description = description;
        this.priority = priority;
    }

    public String getTitle() {

        return title;
    }

    public void setTitle(String title) {

        this.title = title;
    }

    public String getDescription() {

        return description;
    }

    public void setDescription(String description) {

        this.description = description;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {

        this.priority = priority;
    }

    @Override
    public String toString() {
        return "Task{" +
                "title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", priority=" + priority +
                '}';
    }
}

