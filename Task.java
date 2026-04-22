import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Task.java - Represents a single task entity.
 */
public class Task {
    private String taskName;
    private int priority; // 1-5 (5 = Highest)
    private String timestamp;
    
    public Task(String taskName) {
        this.taskName = taskName;
        this.priority = 0;
        this.timestamp = getCurrentTime();
    }
    
    public Task(String taskName, int priority) {
        this.taskName = taskName;
        this.priority = priority;
        this.timestamp = getCurrentTime();
    }
    
    private String getCurrentTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        return sdf.format(new Date());
    }
    
    public String getTaskName() { return taskName; }
    public int getPriority() { return priority; }
    public String getTimestamp() { return timestamp; }
    
    @Override
    public String toString() {
        if (priority > 0) {
            return String.format("[P%d] %-20s | Added at: %s", priority, taskName, timestamp);
        }
        return String.format("%-25s | Added at: %s", taskName, timestamp);
    }
}