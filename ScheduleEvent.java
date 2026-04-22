/**
 * ScheduleEvent.java - คลาสสำหรับเก็บกิจกรรมในตาราง
 */
public class ScheduleEvent {
    private String time;
    private String activity;
    
    public ScheduleEvent(String time, String activity) {
        this.time = time;
        this.activity = activity;
    }
    
    public String getTime() {
        return time;
    }
    
    public String getActivity() {
        return activity;
    }
    
    @Override
    public String toString() {
        return time + " - " + activity;
    }
}
