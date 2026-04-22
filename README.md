# 🎯 Task & Schedule Manager

โปรแกรมจัดการงานและตารางชีวิตประจำวัน (Console Application)
สร้างด้วย Java โดยใช้ Data Structures หลัก 4 แบบ

---

## 📚 Data Structures ที่ใช้

### 1. **Queue (คิว)** - TaskQueue.java
- **โครงสร้าง**: FIFO (First In First Out)
- **การใช้งาน**: จัดการงานทั่วไป ทำตามลำดับที่เพิ่มเข้ามา
- **Operations**: 
  - `enqueue()` - เพิ่มงานเข้าคิว
  - `dequeue()` - ดึงงานออกมาทำ
  - `peek()` - ดูงานหน้าสุด

### 2. **Stack (สแตก)** - TaskStack.java
- **โครงสร้าง**: LIFO (Last In First Out)
- **การใช้งาน**: เก็บประวัติงานที่เสร็จแล้ว, รองรับ Undo
- **Operations**:
  - `push()` - เพิ่มงานเข้าประวัติ
  - `pop()` - ดึงงานล่าสุดออก (Undo)
  - `peek()` - ดูงานบนสุด

### 3. **Linked List (ลิสต์เชื่อมโยง)** - DailySchedule.java
- **โครงสร้าง**: Singly Linked List
- **การใช้งาน**: จัดเก็บตารางรายวัน เพิ่ม/ลบ/แทรกได้ยืดหยุ่น
- **Operations**:
  - `addEvent()` - เพิ่มกิจกรรมท้ายสุด
  - `insertEvent()` - แทรกกิจกรรมที่ตำแหน่งใดก็ได้
  - `removeEvent()` - ลบกิจกรรม

### 4. **Priority Queue** - PriorityTaskQueue.java
- **โครงสร้าง**: Sorted Linked List
- **การใช้งาน**: จัดการงานด่วนตามความสำคัญ (1-5)
- **Operations**:
  - `enqueue()` - เพิ่มงานตามลำดับ priority
  - `dequeue()` - ดึงงานสำคัญสุดออก

---

## 🚀 วิธีการรัน

### คอมไพล์:
```bash
javac *.java
```

### รันโปรแกรม:
```bash
java TaskScheduleManager
```

---

## 📖 ตัวอย่างการใช้งาน

### ตัวอย่างที่ 1: จัดการงานพื้นฐาน
```
1. เลือก "1. เพิ่มงานเข้าคิว"
   - ใส่ชื่องาน: "ทำการบ้านคณิตศาสตร์"

2. เลือก "1. เพิ่มงานเข้าคิว" อีกครั้ง
   - ใส่ชื่องาน: "อ่านหนังสือ Data Structure"

3. เลือก "3. ดูงานในคิว"
   Output:
   📋 งานในคิว (FIFO):
   1. ทำการบ้านคณิตศาสตร์
   2. อ่านหนังสือ Data Structure
   จำนวนงานทั้งหมด: 2

4. เลือก "2. ทำงานถัดไป"
   Output: ✅ เสร็จสิ้น: ทำการบ้านคณิตศาสตร์
```

### ตัวอย่างที่ 2: ใช้ Priority Queue
```
1. เลือก "10. เพิ่มงานด่วน"
   - ชื่องาน: "ส่งโปรเจค"
   - Priority: 5

2. เลือก "10. เพิ่มงานด่วน"
   - ชื่องาน: "ซื้อของ"
   - Priority: 2

3. เลือก "12. ดูงาน Priority ทั้งหมด"
   Output:
   🎯 งาน Priority:
   1. [P5] ส่งโปรเจค
   2. [P2] ซื้อของ

4. เลือก "11. ทำงานสำคัญที่สุด"
   Output: ✅ เสร็จสิ้นงาน Priority: ส่งโปรเจค [P5]
```

### ตัวอย่างที่ 3: จัดการตารางรายวัน
```
1. เลือก "6. เพิ่มกิจกรรมในตาราง"
   - เวลา: 08:00
   - กิจกรรม: ตื่นนอน

2. เลือก "6" อีกครั้ง
   - เวลา: 12:00
   - กิจกรรม: กินข้าวเที่ยง

3. เลือก "8. แทรกกิจกรรมใหม่"
   - แทรกที่ลำดับ: 2
   - เวลา: 09:00
   - กิจกรรม: เรียน Data Structure

4. เลือก "9. ดูตารางรายวัน"
   Output:
   📅 ตารางรายวัน:
   1. 08:00 - ตื่นนอน
   2. 09:00 - เรียน Data Structure
   3. 12:00 - กินข้าวเที่ยง
```

### ตัวอย่างที่ 4: Undo งาน
```
1. ทำงานเสร็จ (เลือก 2)
   Output: ✅ เสร็จสิ้น: ทำการบ้าน

2. เลือก "4. ยกเลิกงานล่าสุด (Undo)"
   Output: 
   ↩️ ยกเลิกงาน: ทำการบ้าน
   💡 งานถูกนำกลับเข้าคิว
```

---

## 📁 โครงสร้างไฟล์

```
├── Task.java                  # คลาสข้อมูลงาน
├── TaskQueue.java             # Queue implementation
├── TaskStack.java             # Stack implementation
├── ScheduleEvent.java         # คลาสข้อมูลกิจกรรม
├── DailySchedule.java         # Linked List implementation
├── PriorityTaskQueue.java     # Priority Queue implementation
└── TaskScheduleManager.java   # Main program
```

---

## ✨ ฟีเจอร์เด่น

✅ **4 Data Structures ครบ** - Queue, Stack, Linked List, Priority Queue
✅ **Console UI สวยงาม** - ใช้ Box Drawing Characters
✅ **ภาษาไทย** - เมนูและข้อความเป็นภาษาไทย
✅ **Timestamp** - บันทึกเวลาที่เพิ่มงาน
✅ **Flexible** - แทรก/ลบกิจกรรมได้
✅ **Undo Feature** - ยกเลิกงานล่าสุดได้

---

## 🎓 เหมาะสำหรับ

- โปรเจควิชา Data Structure
- ฝึกทำ Console Application
- ทำความเข้าใจ Queue, Stack, Linked List, Priority Queue
- ตัวอย่างการใช้งาน Data Structures จริง

---

## 📊 คะแนนตามเกณฑ์ Group Project

### ✅ Data Structures & Technical Applications (4 คะแนน)
- ใช้ **Queue** สำหรับงานทั่วไป
- ใช้ **Stack** สำหรับ Undo feature
- ใช้ **Linked List** สำหรับตารางรายวัน
- ใช้ **Priority Queue** (Sorted Linked List)

### ✅ Implementation (2 คะแนน)
- โค้ด Java ครบถ้วน
- คอมไพล์และรันได้

### ✅ Execution/Run (2 คะแนน)
- รันได้ไม่มี Error
- ทดสอบครบทุก Feature

### ✅ Presentation (2 คะแนน)
- มี README อธิบายชัดเจน
- UI สวยงาม มี Comment

---

## 💡 Tips

1. **ทดสอบทุก Feature** ก่อนนำเสนอ
2. **เตรียม Demo** โดยใส่ข้อมูลตัวอย่างไว้
3. **อธิบาย Data Structures** ว่าใช้อะไร ทำไม
4. **แสดง Code** ส่วนที่สำคัญ (Enqueue, Dequeue, Push, Pop)

---

## 👥 สำหรับนำเสนอ

### สิ่งที่ควรพูด:
1. **แนะนำแอป**: ทำอะไรได้บ้าง
2. **Data Structures**: ใช้อะไรบ้าง และทำไม
   - Queue → งานทั่วไป (FIFO)
   - Stack → Undo (LIFO)
   - Linked List → ตาราง (Insert/Delete ยืดหยุ่น)
   - Priority Queue → งานด่วน
3. **Demo**: รันโปรแกรมแสดงฟีเจอร์
4. **Code Walkthrough**: อธิบายโค้ดสำคัญ

---

## 📝 หมายเหตุ

- โปรแกรมนี้เป็น Console Application (ไม่มี GUI)
- รองรับภาษาไทย
- ทดสอบบน Java 8 ขึ้นไป

---

## 🙏 ขอให้โชคดีกับการนำเสนอ!

สร้างโดย: Task & Schedule Manager Team 🚀
```

Good luck with your presentation! 🎉
