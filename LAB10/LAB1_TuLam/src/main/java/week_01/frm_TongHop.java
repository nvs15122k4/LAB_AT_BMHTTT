package week_01;

import javax.swing.JOptionPane;

/** Bài nâng cao 01: chương trình tổng hợp 6 thuật toán + lưu lịch sử SQL Server. */
public class frm_TongHop extends javax.swing.JFrame {

    private javax.swing.JLabel jLabel1, jLabel2, jLabel3, jLabel4, jLabel5, lbl_hint, lbl_status;
    private javax.swing.JScrollPane jScrollPane1, jScrollPane2;
    private javax.swing.JTextArea txt_plaintext, txt_ciphertext;
    private javax.swing.JTextField txt_key;
    private javax.swing.JComboBox<String> cbo_algorithm;
    private javax.swing.JButton btn_encrypt, btn_decrypt, btn_open, btn_save, btn_sql, btn_history;

    public frm_TongHop() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private javax.swing.JButton button(String text, int x, int y, int w, int h) {
        javax.swing.JButton b = new javax.swing.JButton(text);
        b.setBounds(x, y, w, h);
        getContentPane().add(b);
        return b;
    }

    private javax.swing.JLabel label(String text, int x, int y, int w, int h) {
        javax.swing.JLabel l = new javax.swing.JLabel(text);
        l.setBounds(x, y, w, h);
        getContentPane().add(l);
        return l;
    }

    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Chương trình tổng hợp - 6 thuật toán");
        getContentPane().setLayout(null);

        jLabel1 = label("CHƯƠNG TRÌNH TỔNG HỢP 6 THUẬT TOÁN CỔ ĐIỂN", 20, 12, 570, 34);
        jLabel1.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 18));

        jLabel2 = label("Thuật toán:", 20, 56, 100, 22);
        cbo_algorithm = new javax.swing.JComboBox<>(new javax.swing.DefaultComboBoxModel<>(CipherTongHop.ALGORITHMS));
        cbo_algorithm.setBounds(120, 53, 200, 28);
        cbo_algorithm.addActionListener(evt -> cbo_algorithmActionPerformed(evt));
        getContentPane().add(cbo_algorithm);
        lbl_hint = label("Khóa mẫu: 3", 335, 56, 255, 22);

        jLabel3 = label("Plaintext:", 20, 92, 100, 22);
        txt_plaintext = new javax.swing.JTextArea(3, 20);
        txt_plaintext.setLineWrap(true);
        jScrollPane1 = new javax.swing.JScrollPane(txt_plaintext);
        jScrollPane1.setBounds(20, 116, 570, 70);
        getContentPane().add(jScrollPane1);

        jLabel4 = label("Key:", 20, 196, 100, 22);
        txt_key = new javax.swing.JTextField("3");
        txt_key.setBounds(20, 220, 200, 28);
        getContentPane().add(txt_key);

        jLabel5 = label("Ciphertext:", 20, 258, 100, 22);
        txt_ciphertext = new javax.swing.JTextArea(3, 20);
        txt_ciphertext.setLineWrap(true);
        jScrollPane2 = new javax.swing.JScrollPane(txt_ciphertext);
        jScrollPane2.setBounds(20, 282, 570, 70);
        getContentPane().add(jScrollPane2);

        btn_encrypt = button("Encrypt", 20, 364, 100, 30);
        btn_encrypt.addActionListener(evt -> btn_encryptActionPerformed(evt));
        btn_decrypt = button("Decrypt", 130, 364, 100, 30);
        btn_decrypt.addActionListener(evt -> btn_decryptActionPerformed(evt));
        btn_open = button("Open File", 240, 364, 110, 30);
        btn_open.addActionListener(evt -> btn_openActionPerformed(evt));
        btn_save = button("Save File", 360, 364, 110, 30);
        btn_save.addActionListener(evt -> btn_saveActionPerformed(evt));
        btn_sql = button("Kết nối SQL Server", 20, 404, 170, 30);
        btn_sql.addActionListener(evt -> btn_sqlActionPerformed(evt));
        btn_history = button("Xem lịch sử", 200, 404, 130, 30);
        btn_history.addActionListener(evt -> btn_historyActionPerformed(evt));

        lbl_status = label("Sẵn sàng.", 20, 446, 570, 22);

        getContentPane().setPreferredSize(new java.awt.Dimension(610, 490));
        pack();
    }

    private void cbo_algorithmActionPerformed(java.awt.event.ActionEvent evt) {
        String algorithm = (String) cbo_algorithm.getSelectedItem();
        txt_key.setText(CipherTongHop.sampleKey(algorithm));
        lbl_hint.setText("Khóa mẫu: " + CipherTongHop.sampleKey(algorithm));
    }

    private void btn_encryptActionPerformed(java.awt.event.ActionEvent evt) {
        String algorithm = (String) cbo_algorithm.getSelectedItem();
        String input = txt_plaintext.getText();
        try {
            String result = CipherTongHop.encrypt(algorithm, input, txt_key.getText());
            txt_ciphertext.setText(result);
            String saved = HistoryDao.tryInsert(algorithm, "ENCRYPT", input, result);
            lbl_status.setText("Đã mã hóa " + algorithm + ". " + saved);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_decryptActionPerformed(java.awt.event.ActionEvent evt) {
        String algorithm = (String) cbo_algorithm.getSelectedItem();
        String input = txt_ciphertext.getText();
        try {
            String result = CipherTongHop.decrypt(algorithm, input, txt_key.getText());
            txt_plaintext.setText(result);
            String saved = HistoryDao.tryInsert(algorithm, "DECRYPT", input, result);
            lbl_status.setText("Đã giải mã " + algorithm + ". " + saved);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_openActionPerformed(java.awt.event.ActionEvent evt) {
        String path = FileTextIO.openText(this, txt_ciphertext);
        if (path != null) {
            lbl_status.setText("Đã mở tệp: " + path);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        String path = FileTextIO.saveText(this, txt_ciphertext, "ciphertext.txt");
        if (path != null) {
            lbl_status.setText("Đã lưu tệp: " + path);
        }
    }

    private void btn_sqlActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_KetNoiSQL().setVisible(true);
    }

    private void btn_historyActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_LichSu().setVisible(true);
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_TongHop().setVisible(true));
    }
}
