import java.util.Scanner;

public class TaskScheduleManager {
    private TaskQueue taskQueue = new TaskQueue();
    private TaskStack taskHistory = new TaskStack();
    private DailySchedule schedule = new DailySchedule();
    private PriorityTaskQueue priorityQueue = new PriorityTaskQueue();
    private Scanner scanner = new Scanner(System.in);
    
    public void run() {
        boolean running = true;
        while (running) {
            printHeader();
            showMenu();
            int choice = getIntInput("Select an option: ");
            System.out.println();
            
            switch (choice) {
                case 1: addTask(); break;
                case 2: completeTask(); break;
                case 3: taskQueue.displayAll(); break;
                case 4: undoTask(); break;
                case 5: taskHistory.displayHistory(); break;
                case 6: addEvent(); break;
                case 7: removeEvent(); break;
                case 9: schedule.displaySchedule(); break;
                case 10: addPriorityTask(); break;
                case 11: completePriorityTask(); break;
                case 12: priorityQueue.displayAll(); break;
                case 13: showSummary(); break;
                case 0: 
                    System.out.println("Exiting... Have a productive day!");
                    running = false; 
                    break;
                default: System.out.println("❌ Invalid choice. Try again.");
            }
            if (running) pressEnterToContinue();
        }
    }
    
    private void printHeader() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║         ✨ TASK & SCHEDULE MANAGER Pro ✨          ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
    }

    private void showMenu() {
        System.out.println(" [1] Add Task to Queue      [6] Add Schedule Event");
        System.out.println(" [2] Complete Next Task     [7] Remove Event");
        System.out.println(" [3] View Task Queue        [9] View Full Schedule");
        System.out.println(" ────────────────────────────────────────────────────");
        System.out.println(" [4] Undo Last Completion   [10] Add Priority Task");
        System.out.println(" [5] View History Log       [11] Complete Priority Task");
        System.out.println(" ────────────────────────────────────────────────────");
        System.out.println(" [13] Overall Statistics    [0] Exit Program");
        System.out.println(" ────────────────────────────────────────────────────");
    }

    // --- LOGIC WRAPPERS (ENGLISH) ---
    private void addTask() {
        System.out.print("Enter Task Name: ");
        taskQueue.enqueue(new Task(scanner.nextLine()));
    }

    private void completeTask() {
        Task t = taskQueue.dequeue();
        if (t != null) {
            System.out.println("✅ Task Completed: " + t.getTaskName());
            taskHistory.push(t);
        } else System.out.println("❌ No tasks in queue!");
    }

    private void undoTask() {
        Task t = taskHistory.pop();
        if (t != null) {
            System.out.println("↩️ Undo successful: " + t.getTaskName());
            taskQueue.enqueue(t);
        } else System.out.println("❌ Nothing to undo!");
    }

    private void addEvent() {
        System.out.print("Time (e.g., 09:00): ");
        String time = scanner.nextLine();
        System.out.print("Activity: ");
        String activity = scanner.nextLine();
        schedule.addEvent(time, activity);
    }

    private void removeEvent() {
        schedule.displaySchedule();
        int idx = getIntInput("Enter index to remove: ");
        schedule.removeEvent(idx);
    }

    private void addPriorityTask() {
        System.out.print("Urgent Task Name: ");
        String name = scanner.nextLine();
        int p = getIntInput("Priority Level (1-5): ");
        priorityQueue.enqueue(new Task(name, p));
    }

    private void completePriorityTask() {
        Task t = priorityQueue.dequeue();
        if (t != null) {
            System.out.println("🔥 Completed High Priority: " + t.getTaskName());
            taskHistory.push(t);
        } else System.out.println("❌ No urgent tasks!");
    }

    private void showSummary() {
        System.out.println("--- System Summary ---");
        System.out.println("Pending Tasks: " + taskQueue.size());
        System.out.println("Urgent Tasks: " + priorityQueue.size());
        System.out.println("History Count: " + taskHistory.size());
    }

    private void pressEnterToContinue() {
        System.out.print("\nPress Enter to return to menu...");
        scanner.nextLine();
    }

    private int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("❌ Numbers only! " + prompt);
        }
        int val = scanner.nextInt();
        scanner.nextLine();
        return val;
    }

    public static void main(String[] args) {
        new TaskScheduleManager().run();
    }
}