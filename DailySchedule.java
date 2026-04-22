/**
 * DailySchedule.java - จัดการตารางรายวันแบบ Linked List
 */
public class DailySchedule {
    private Node head;
    private int size;
    
    private class Node {
        ScheduleEvent event;
        Node next;
        
        Node(ScheduleEvent event) {
            this.event = event;
            this.next = null;
        }
    }
    
    public DailySchedule() {
        this.head = null;
        this.size = 0;
    }
    
    // เพิ่มกิจกรรมในตาราง
    public void addEvent(String time, String activity) {
        ScheduleEvent event = new ScheduleEvent(time, activity);
        Node newNode = new Node(event);
        
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
        System.out.println("✅ เพิ่มกิจกรรม: " + time + " - " + activity);
    }
    
    // ลบกิจกรรมตามลำดับ
    public void removeEvent(int index) {
        if (head == null || index < 1 || index > size) {
            System.out.println("❌ ไม่พบกิจกรรมที่ " + index);
            return;
        }
        
        if (index == 1) {
            System.out.println("🗑️ ลบกิจกรรม: " + head.event);
            head = head.next;
            size--;
            return;
        }
        
        Node current = head;
        for (int i = 1; i < index - 1; i++) {
            current = current.next;
        }
        
        System.out.println("🗑️ ลบกิจกรรม: " + current.next.event);
        current.next = current.next.next;
        size--;
    }
    
    // แทรกกิจกรรมที่ตำแหน่งใดก็ได้
    public void insertEvent(int index, String time, String activity) {
        if (index < 1 || index > size + 1) {
            System.out.println("❌ ตำแหน่งไม่ถูกต้อง!");
            return;
        }
        
        ScheduleEvent event = new ScheduleEvent(time, activity);
        Node newNode = new Node(event);
        
        if (index == 1) {
            newNode.next = head;
            head = newNode;
        } else {
            Node current = head;
            for (int i = 1; i < index - 1; i++) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
        size++;
        System.out.println("✅ แทรกกิจกรรม: " + time + " - " + activity);
    }
    
    // แสดงตารางทั้งหมด
    public void displaySchedule() {
        if (head == null) {
            System.out.println("📅 ตารางว่าง - ยังไม่มีกิจกรรม");
            return;
        }
        
        System.out.println("\n📅 ตารางรายวัน (Linked List):");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        Node current = head;
        int count = 1;
        while (current != null) {
            System.out.println(count + ". " + current.event);
            current = current.next;
            count++;
        }
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("จำนวนกิจกรรม: " + size);
    }
    
    public boolean isEmpty() {
        return head == null;
    }
    
    public int size() {
        return size;
    }
}
