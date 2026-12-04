package week_01;

/** Cửa sổ chính: mở từng form của bài lab (chạy khi Run Project / F6). */
public class frm_Menu extends javax.swing.JFrame {

    private javax.swing.JButton btn_caesar, btn_vigenere, btn_railfence, btn_playfair,
            btn_transposition, btn_autokey, btn_tonghop, btn_tancong, btn_sql;

    public frm_Menu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private javax.swing.JButton button(String text, int x, int y, Runnable open) {
        javax.swing.JButton b = new javax.swing.JButton(text);
        b.setBounds(x, y, 200, 30);
        b.addActionListener(evt -> open.run());
        getContentPane().add(b);
        return b;
    }

    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LAB 1 - Mã hóa đối xứng cổ điển");
        getContentPane().setLayout(null);

        javax.swing.JLabel t = new javax.swing.JLabel("LAB 1 - MÃ HÓA ĐỐI XỨNG CỔ ĐIỂN");
        t.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 20));
        t.setBounds(20, 14, 640, 38);
        getContentPane().add(t);
        javax.swing.JLabel s = new javax.swing.JLabel("Chọn một bài để mở form tương ứng:");
        s.setBounds(20, 58, 640, 22);
        getContentPane().add(s);

        btn_caesar = button("1.1 Caesar", 20, 90, () -> new frm_Caesar().setVisible(true));
        btn_vigenere = button("1.2 Vigenère", 240, 90, () -> new frm_Vigenere().setVisible(true));
        btn_railfence = button("1.3 Rail Fence", 460, 90, () -> new frm_RailFence().setVisible(true));
        btn_playfair = button("1.4 Playfair", 20, 130, () -> new frm_Playfair().setVisible(true));
        btn_transposition = button("1.5 Transposition", 240, 130, () -> new frm_Transposition().setVisible(true));
        btn_autokey = button("1.6 Autokey", 460, 130, () -> new frm_Autokey().setVisible(true));
        btn_tonghop = button("Nâng cao 01 - Tổng hợp", 20, 180, () -> new frm_TongHop().setVisible(true));
        btn_tancong = button("Nâng cao 02 - Tấn công", 240, 180, () -> new frm_TanCong().setVisible(true));
        btn_sql = button("Kết nối SQL Server", 460, 180, () -> new frm_KetNoiSQL().setVisible(true));

        javax.swing.JLabel n = new javax.swing.JLabel("Mỗi form mở ra là một cửa sổ riêng; đóng form con không làm tắt chương trình.");
        n.setBounds(20, 228, 640, 22);
        getContentPane().add(n);

        getContentPane().setPreferredSize(new java.awt.Dimension(680, 270));
        pack();
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_Menu().setVisible(true));
    }
}
