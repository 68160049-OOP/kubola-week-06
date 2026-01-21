import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Lab06_6 {

    public static void main(String[] args) {
        JFrame frame = new JFrame("แกลเลอรีรูปภาพ (5 รูป)");
        frame.setSize(700, 400); // ขยายหน้าต่างหลักให้กว้างขึ้นหน่อย
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null); // จัดหน้าต่างหลักให้อยู่กลางจอ

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        // --- 1. แก้ไขรายชื่อไฟล์รูปให้ครบอย่างน้อย 5 รูป ---
        // (*** อย่าลืมหาไฟล์รูปมาใส่ในโฟลเดอร์ images ให้ชื่อตรงกันนะครับ ***)
        String[] images = {
                "8257287028_IMG_4026.png",
                "main.png",
                "small.jpg",
                "png-clipart-tsunayoshi-sawada-lambo-ryohei-sasagawa-kyoya-hibari-hayato-gokudera-reborn-chibi-cartoon.png",
                "chibi_natsu_dragnil_by_yiksnapix_dhzlfjx-fullview.jpg"
        };

        for (String path : images) {
            ImageIcon icon = new ImageIcon(path);

            // เช็คว่าโหลดรูปได้จริงไหม (กัน error ถ้าลืมใส่ไฟล์)
            if (icon.getIconWidth() <= 0) {
                System.out.println("หาไฟล์ไม่เจอ: " + path);
                continue;
            }

            // โหลดและย่อรูป
            Image img = icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
            JLabel label = new JLabel(new ImageIcon(img));

            // เปลี่ยนเมาส์เป็นรูปมือ
            label.setCursor(new Cursor(Cursor.HAND_CURSOR));

            // เมื่อคลิกรูป
            label.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    showLargeImage(path);
                }
            });

            panel.add(label);
        }

        // เพิ่ม ScrollPane เผื่อรูปเยอะจะเลื่อนได้
        frame.add(new JScrollPane(panel));
        frame.setVisible(true);
    }

    // แสดงรูปขนาดใหญ่
    private static void showLargeImage(String path) {
        JFrame imgFrame = new JFrame("รูปขนาดใหญ่");

        // --- 2. ปรับขนาดหน้าต่างใหม่เป็น 800x800 ---
        imgFrame.setSize(800, 800);

        // ใช้ DISPOSE เพื่อไม่ให้ปิดโปรแกรมหลักเมื่อปิดรูป
        imgFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        ImageIcon icon = new ImageIcon(path);
        JLabel imgLabel = new JLabel(icon);
        imgLabel.setHorizontalAlignment(SwingConstants.CENTER); // จัดรูปกึ่งกลาง

        imgFrame.add(new JScrollPane(imgLabel));
        imgFrame.setLocationRelativeTo(null); // จัดกลางจอ
        imgFrame.setVisible(true);
    }
}