/**
 * TaskStack.java - เก็บประวัติงานแบบ Stack (LIFO)
 */
public class TaskStack {
    private Node top;
    private int size;
    
    private class Node {
        Task task;
        Node next;
        
        Node(Task task) {
            this.task = task;
            this.next = null;
        }
    }
    
    public TaskStack() {
        this.top = null;
        this.size = 0;
    }
    
    // เพิ่มงานเข้า Stack (Push)
    public void push(Task task) {
        Node newNode = new Node(task);
        newNode.next = top;
        top = newNode;
        size++;
    }
    
    // ดึงงานออกจาก Stack (Pop)
    public Task pop() {
        if (isEmpty()) {
            System.out.println("❌ ไม่มีประวัติงาน!");
            return null;
        }
        
        Task task = top.task;
        top = top.next;
        size--;
        return task;
    }
    
    // ดูงานบนสุด (Peek)
    public Task peek() {
        if (isEmpty()) {
            return null;
        }
        return top.task;
    }
    
    // ตรวจสอบว่า Stack ว่างหรือไม่
    public boolean isEmpty() {
        return top == null;
    }
    
    // นับจำนวนงานในประวัติ
    public int size() {
        return size;
    }
    
    // แสดงประวัติทั้งหมด
    public void displayHistory() {
        if (isEmpty()) {
            System.out.println("📚 ยังไม่มีประวัติงาน");
            return;
        }
        
        System.out.println("\n📚 ประวัติงานที่เสร็จแล้ว (LIFO - ล่าสุดก่อน):");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        Node current = top;
        int count = 1;
        while (current != null) {
            System.out.println(count + ". " + current.task);
            current = current.next;
            count++;
        }
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("จำนวนงานที่ทำแล้ว: " + size);
    }
}
