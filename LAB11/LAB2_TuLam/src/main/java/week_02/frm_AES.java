package week_02;

import javax.swing.JOptionPane;

/** Bài 2.3: AES-GCM kèm đăng ký / đăng nhập (SQL Server) và Ticket phiên. */
public class frm_AES extends javax.swing.JFrame {

    /** Tên người dùng đã Login thành công; null = chưa đăng nhập. */
    private String currentUser = null;

    private javax.swing.JTextField txt_username, txt_ticket, txt_key;
    private javax.swing.JPasswordField txt_password;
    private javax.swing.JTextArea txt_plaintext, txt_ciphertext;
    private javax.swing.JButton btn_sql, btn_register, btn_login, btn_encrypt, btn_decrypt, btn_save, btn_open;
    private javax.swing.JLabel lbl_status;

    public frm_AES() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private javax.swing.JLabel label(String text, int x, int y, int w, int h) {
        javax.swing.JLabel l = new javax.swing.JLabel(text);
        l.setBounds(x, y, w, h);
        getContentPane().add(l);
        return l;
    }

    private javax.swing.JButton button(String text, int x, int y, int w) {
        javax.swing.JButton b = new javax.swing.JButton(text);
        b.setBounds(x, y, w, 30);
        getContentPane().add(b);
        return b;
    }

    private javax.swing.JTextArea area(int y) {
        javax.swing.JTextArea t = new javax.swing.JTextArea(3, 20);
        t.setLineWrap(true);
        javax.swing.JScrollPane sp = new javax.swing.JScrollPane(t);
        sp.setBounds(20, y, 570, 70);
        getContentPane().add(sp);
        return t;
    }

    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("AES Cipher - Register / Login");
        getContentPane().setLayout(null);

        label("AES-GCM - ĐĂNG KÝ / ĐĂNG NHẬP (SQL SERVER)", 20, 12, 570, 34).setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 18));
        label("Username:", 20, 58, 100, 22);
        txt_username = new javax.swing.JTextField("sinhvien01");
        txt_username.setBounds(120, 55, 250, 28);
        getContentPane().add(txt_username);
        label("Password:", 20, 94, 100, 22);
        txt_password = new javax.swing.JPasswordField("");
        txt_password.setBounds(120, 91, 250, 28);
        getContentPane().add(txt_password);
        label("(ít nhất 8 ký tự)", 380, 94, 210, 22);

        btn_sql = button("Kết nối SQL Server", 20, 130, 170);
        btn_sql.addActionListener(evt -> btn_sqlActionPerformed(evt));
        btn_register = button("Register", 200, 130, 110);
        btn_register.addActionListener(evt -> btn_registerActionPerformed(evt));
        btn_login = button("Login", 320, 130, 110);
        btn_login.addActionListener(evt -> btn_loginActionPerformed(evt));

        label("Ticket:", 20, 174, 100, 22);
        txt_ticket = new javax.swing.JTextField("");
        txt_ticket.setEditable(false);
        txt_ticket.setBounds(120, 171, 420, 28);
        getContentPane().add(txt_ticket);

        label("Plaintext:", 20, 210, 100, 22);
        txt_plaintext = area(234);
        label("Key AES:", 20, 314, 100, 22);
        txt_key = new javax.swing.JTextField("");
        txt_key.setBounds(120, 311, 300, 28);
        getContentPane().add(txt_key);
        label("Mật khẩu để tạo khóa AES-256", 430, 314, 260, 22);
        label("Ciphertext:", 20, 350, 100, 22);
        txt_ciphertext = area(374);

        btn_encrypt = button("Encrypt", 20, 454, 100);
        btn_encrypt.addActionListener(evt -> btn_encryptActionPerformed(evt));
        btn_decrypt = button("Decrypt", 130, 454, 100);
        btn_decrypt.addActionListener(evt -> btn_decryptActionPerformed(evt));
        btn_save = button("Save File", 240, 454, 120);
        btn_save.addActionListener(evt -> btn_saveActionPerformed(evt));
        btn_open = button("Open File", 370, 454, 120);
        btn_open.addActionListener(evt -> btn_openActionPerformed(evt));
        lbl_status = label("Sẵn sàng.", 20, 496, 570, 36);
        lbl_status.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        getContentPane().setPreferredSize(new java.awt.Dimension(710, 546));
        pack();
    }

    private void btn_sqlActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_KetNoiSQL().setVisible(true);
    }

    private void btn_registerActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String user = txt_username.getText().trim();
            UserDao.register(user, txt_password.getPassword());
            HistoryDao.tryInsert("AES", "REGISTER", user, 0, 0);
            lbl_status.setText("Register thành công: " + user + ". Bấm Login để đăng nhập.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi SQL Server: " + ex.getMessage(),
                    "Lỗi SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_loginActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String user = txt_username.getText().trim();
            if (UserDao.login(user, txt_password.getPassword())) {
                currentUser = user;
                txt_ticket.setText(UserDao.newTicket());
                HistoryDao.tryInsert("AES", "LOGIN", user, 0, 0);
                lbl_status.setText("Login thành công: " + user + ". Có thể dùng Encrypt/Decrypt.");
            } else {
                currentUser = null;
                txt_ticket.setText("");
                JOptionPane.showMessageDialog(this, "Sai username hoặc mật khẩu.",
                        "Login thất bại", JOptionPane.ERROR_MESSAGE);
            }
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi SQL Server: " + ex.getMessage(),
                    "Lỗi SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_encryptActionPerformed(java.awt.event.ActionEvent evt) {
        if (currentUser == null) {
            JOptionPane.showMessageDialog(this, "Hãy Login trước khi dùng AES.");
            return;
        }
        String plaintext = txt_plaintext.getText();
        if (plaintext.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Plaintext trước khi mã hóa.");
            return;
        }
        try {
            String ciphertext = AESCipher.encrypt(plaintext, txt_key.getText());
            txt_ciphertext.setText(ciphertext);
            lbl_status.setText("<html>Đã mã hóa AES. " + HistoryDao.tryInsert("AES", "ENCRYPT", currentUser,
                    plaintext.length(), ciphertext.length()) + "</html>");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Mã hóa thất bại:\n" + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_decryptActionPerformed(java.awt.event.ActionEvent evt) {
        if (currentUser == null) {
            JOptionPane.showMessageDialog(this, "Hãy Login trước khi dùng AES.");
            return;
        }
        String ciphertext = txt_ciphertext.getText();
        if (ciphertext.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Ciphertext trước khi giải mã.");
            return;
        }
        try {
            String plaintext = AESCipher.decrypt(ciphertext, txt_key.getText());
            txt_plaintext.setText(plaintext);
            lbl_status.setText("<html>Đã giải mã AES. " + HistoryDao.tryInsert("AES", "DECRYPT", currentUser,
                    ciphertext.length(), plaintext.length()) + "</html>");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Giải mã thất bại: sai Key hoặc bản mã bị sửa.\n" + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        String path = FileTextIO.saveText(this, txt_ciphertext, "aes_ciphertext.txt");
        if (path != null) {
            lbl_status.setText("Đã lưu tệp: " + path);
        }
    }

    private void btn_openActionPerformed(java.awt.event.ActionEvent evt) {
        String path = FileTextIO.openText(this, txt_ciphertext);
        if (path != null) {
            lbl_status.setText("Đã mở tệp: " + path);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_AES().setVisible(true));
    }
}
