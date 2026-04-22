/**
 * PriorityTaskQueue.java - จัดการงานตามความสำคัญ (Priority Queue)
 * ใช้ Sorted Linked List - งานที่มี priority สูงจะอยู่หน้าสุด
 */
public class PriorityTaskQueue {
    private Node head;
    private int size;
    
    private class Node {
        Task task;
        Node next;
        
        Node(Task task) {
            this.task = task;
            this.next = null;
        }
    }
    
    public PriorityTaskQueue() {
        this.head = null;
        this.size = 0;
    }
    
    // เพิ่มงานตามลำดับความสำคัญ (สูงสุดอยู่หน้าสุด)
    public void enqueue(Task task) {
        Node newNode = new Node(task);
        
        // ถ้าคิวว่างหรืองานใหม่มี priority สูงกว่า head
        if (head == null || task.getPriority() > head.task.getPriority()) {
            newNode.next = head;
            head = newNode;
        } else {
            // หาตำแหน่งที่เหมาะสมตาม priority
            Node current = head;
            while (current.next != null && 
                   current.next.task.getPriority() >= task.getPriority()) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
        
        size++;
        System.out.println("✅ เพิ่มงาน Priority [" + task.getPriority() + "]: " + 
                          task.getTaskName());
    }
    
    // ดึงงานที่สำคัญที่สุดออกมา (Dequeue)
    public Task dequeue() {
        if (isEmpty()) {
            System.out.println("❌ ไม่มีงาน Priority!");
            return null;
        }
        
        Task task = head.task;
        head = head.next;
        size--;
        return task;
    }
    
    // ดูงานที่สำคัญที่สุด (Peek)
    public Task peek() {
        if (isEmpty()) {
            return null;
        }
        return head.task;
    }
    
    // ตรวจสอบว่าคิวว่างหรือไม่
    public boolean isEmpty() {
        return head == null;
    }
    
    // นับจำนวนงาน
    public int size() {
        return size;
    }
    
    // แสดงงานทั้งหมดเรียงตาม Priority
    public void displayAll() {
        if (isEmpty()) {
            System.out.println("🎯 ไม่มีงาน Priority");
            return;
        }
        
        System.out.println("\n🎯 งาน Priority (เรียงตามความสำคัญ):");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        Node current = head;
        int count = 1;
        while (current != null) {
            System.out.println(count + ". " + current.task);
            current = current.next;
            count++;
        }
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("จำนวนงาน Priority: " + size);
    }
}
