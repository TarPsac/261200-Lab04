// Pongsapak Apichai 680610772
public class HealthRecord {
    private int height;
    private static final int MIN_PERMITTED_HEIGHT = 30;
    private static final int MAX_PERMITTED_HEIGHT = 275;
    private static final int DEFAULT_HEIGHT = 165;

    private static int tallestHeight = MIN_PERMITTED_HEIGHT;
    private static int shortestHeight = MAX_PERMITTED_HEIGHT;

    // เพิ่ม 2 ตัวนี้มาไว้นับจำนวนคนกับเก็บค่าเฉลี่ยความสูง
    private static int counter = 0;
    private static double averageHeight = 0.0;

    public HealthRecord(int height) {
        // เรียก setHeight ก่อนค่อยบวก counter นะ เพราะในสูตรค่าเฉลี่ยต้องใช้จำนวนคนก่อนหน้า (n)
        this.setHeight(height);
        counter++; // สร้างเสร็จแล้วค่อยบวกจำนวนคนเพิ่มทีละ 1
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        // เช็กก่อนว่าความสูงที่รับมาอยู่ในช่วงที่กำหนดมั้ย ถ้าหลุดขอบก็ปัดเป็นค่า default เลย
        if (MIN_PERMITTED_HEIGHT <= height && height <= MAX_PERMITTED_HEIGHT)
            this.height = height;
        else
            this.height = DEFAULT_HEIGHT;

        // อัปเดตคนสูงสุดกับเตี้ยสุด
        if (this.height > tallestHeight) {
            tallestHeight = this.height;
        }

        if (this.height < shortestHeight) {
            shortestHeight = this.height;
        }

        // คำนวณค่าเฉลี่ยใหม่ตามสูตรอาจารย์: (ค่าเฉลี่ยเดิม * จำนวนคนเดิม + ความสูงใหม่) / (จำนวนคนเดิม + 1)
        // กรณีคนแรกสุด counter จะเป็น 0 สูตรมันก็จะหาร 1 ได้ค่าความสูงคนแรกพอดี ไม่พัง
        averageHeight = (averageHeight * counter + this.height) / (counter + 1);
    }

    public static int getTallestHeight() {
        return tallestHeight;
    }

    public static int getShortestHeight() {
        return shortestHeight;
    }

    // ตัวดึงค่าเฉลี่ยความสูงออกไปใช้
    public static double getAverageHeight() {
        return averageHeight;
    }

    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    public static String getClassDetails() {
        // เพิ่มบรรทัดแสดงค่าเฉลี่ยต่อท้ายเข้าไป
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight() + "\n" +
                "The average height (cm): " + getAverageHeight();
    }
}
