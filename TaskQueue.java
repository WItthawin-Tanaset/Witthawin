/**
 * TaskQueue.java - จัดการงานแบบ Queue (FIFO)
 */
public class TaskQueue {
    private Node front;
    private Node rear;
    private int size;
    
    private class Node {
        Task task;
        Node next;
        
        Node(Task task) {
            this.task = task;
            this.next = null;
        }
    }
    
    public TaskQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }
    
    // เพิ่มงานเข้า Queue (Enqueue)
    public void enqueue(Task task) {
        Node newNode = new Node(task);
        
        if (isEmpty()) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
        System.out.println("✅ เพิ่มงาน: " + task.getTaskName() + " เข้าคิว");
    }
    
    // ดึงงานออกจาก Queue (Dequeue)
    public Task dequeue() {
        if (isEmpty()) {
            System.out.println("❌ ไม่มีงานในคิว!");
            return null;
        }
        
        Task task = front.task;
        front = front.next;
        
        if (front == null) {
            rear = null;
        }
        
        size--;
        return task;
    }
    
    // ดูงานหน้าสุด (Peek)
    public Task peek() {
        if (isEmpty()) {
            return null;
        }
        return front.task;
    }
    
    // ตรวจสอบว่าคิวว่างหรือไม่
    public boolean isEmpty() {
        return front == null;
    }
    
    // นับจำนวนงานในคิว
    public int size() {
        return size;
    }
    
    // แสดงงานทั้งหมดในคิว
    public void displayAll() {
        if (isEmpty()) {
            System.out.println("📋 คิวว่าง - ไม่มีงาน");
            return;
        }
        
        System.out.println("\n📋 งานในคิว (FIFO - ทำก่อนได้ก่อน):");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        Node current = front;
        int count = 1;
        while (current != null) {
            System.out.println(count + ". " + current.task);
            current = current.next;
            count++;
        }
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("จำนวนงานทั้งหมด: " + size);
    }
}
