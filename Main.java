import java.util.*;

public class Main {
    static ArrayList<String> tasks = new ArrayList<>();
    static ArrayList<String> status = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("TaskFlow Organizer v1");
        tasks.add("Review code"); status.add("Pending");
        tasks.add("Answer support"); status.add("Done");

        while (true) {
            System.out.println("\n1. View Tasks  2. Add Task  3. Mark Done  4. Exit");
            int c = sc.nextInt(); sc.nextLine();

            if (c == 1) viewTasks();
            else if (c == 2) addTask();
            else if (c == 3) markDone();
            else if (c == 4) break;
        }
    }

    static void viewTasks() {
        System.out.println("TASKS:");
        for (int i = 0; i < tasks.size(); i++)
            System.out.println((i+1) + ". " + tasks.get(i) + " [" + status.get(i) + "]");
    }

    static void addTask() {
        System.out.print("New task: ");
        tasks.add(sc.nextLine()); status.add("Pending");
        System.out.println("Added!");
    }

    static void markDone() {
        viewTasks();
        System.out.print("Task # done: ");
        int i = sc.nextInt() - 1;
        status.set(i, "Done");
    }
}