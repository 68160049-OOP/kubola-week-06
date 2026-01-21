import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Lab06_4 {

    public static void main(String[] args) {

        // สร้างหน้าต่างหลัก
        JFrame f = new JFrame("Button with Image");
        f.setSize(300, 250);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);

        ImageIcon pic1 = new ImageIcon("small.jpg");

        // ย่อรูปภาพเพื่อนำไปใส่ในปุ่ม (Button)
        Image img = pic1.getImage();
        // ย่อเหลือ 120x120 สำหรับใส่ในปุ่ม
        Image scaledImg = img.getScaledInstance(120, 120, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImg);

        // สร้างปุ่มโดยใช้รูปที่ย่อแล้ว
        JButton b1 = new JButton(scaledIcon);
        b1.setPreferredSize(new Dimension(150, 150)); // กำหนดขนาดปุ่ม

        // เหตุการณ์เมื่อคลิกปุ่ม (ส่วนที่แก้ไข)
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                // --- เริ่มส่วนที่แก้ไข ---

                // สร้างหน้าต่างใหม่สำหรับโชว์รูปใหญ่
                JFrame popUpFrame = new JFrame("Full Size Image");

                // สำคัญ: ใช้ DISPOSE_ON_CLOSE เพื่อให้ปิดแค่หน้าต่างรูป ไม่ปิดโปรแกรมหลัก
                popUpFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

                // สร้าง JLabel เพื่อใส่รูปต้นฉบับ (pic1) ที่ยังไม่ได้ย่อ
                JLabel imageLabel = new JLabel(pic1);

                // เพิ่มรูปลงในหน้าต่างใหม่
                popUpFrame.add(imageLabel);

                // สั่งให้หน้าต่างขยายขนาดพอดีกับรูปภาพอัตโนมัติ
                popUpFrame.pack();

                // จัดให้อยู่กึ่งกลางและแสดงผล
                popUpFrame.setLocationRelativeTo(null);
                popUpFrame.setVisible(true);

                // --- จบส่วนที่แก้ไข ---
            }
        });

        // จัด layout และเพิ่มปุ่มลงหน้าต่างหลัก
        f.setLayout(new FlowLayout());
        f.add(b1);

        f.setVisible(true);
    }
}