public class Main {
    public static void main(String[] args) {
        // ลองปริ้นท์ค่าเริ่มต้นดูก่อนสร้าง object
        System.out.println(HealthRecord.getTallestHeight());
        System.out.println(HealthRecord.getShortestHeight());

        HealthRecord student1 = new HealthRecord(120);
        System.out.println(HealthRecord.getTallestHeight());
        System.out.println(HealthRecord.getShortestHeight());

        HealthRecord student2 = new HealthRecord(55);
        System.out.println(HealthRecord.getTallestHeight());
        System.out.println(HealthRecord.getShortestHeight());

        // ลองใส่ค่าเกินขอบเขต (280) มันควรจะเด้งไปใช้ค่า default (165) แทน
        HealthRecord student3 = new HealthRecord(280);

        // แสดงข้อมูลของแต่ละคน
        System.out.println(student1.getDetails()); // Expected: 120
        System.out.println(student2.getDetails()); // Expected: 55
        System.out.println(student3.getDetails()); // Expected: 165

        // แสดงสถิติรวมทั้งคลาส (สูงสุด, ต่ำสุด, แล้วก็ค่าเฉลี่ย)
        // ค่าเฉลี่ยควรได้ (120 + 55 + 165) / 3 = 113.333...
        System.out.println(HealthRecord.getClassDetails());
    }
}

