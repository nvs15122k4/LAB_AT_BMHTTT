package week_05;

import java.nio.file.Path;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class frm_FileHash extends javax.swing.JFrame {

    private JTextField txt_path, txt_hash;
    private JButton btn_choose, btn_hash, btn_save, btn_verify;
    private JLabel lbl_result, lbl_status;

    public frm_FileHash() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        UiKit.frame(this, "File Hash - SHA-256", 660, 290, true);
        UiKit.title(this, "KIỂM TRA TÍNH TOÀN VẸN TỆP (SHA-256)", 20, 10, 620);
        UiKit.label(this, "Tệp:", 20, 56, 100, 22);
        txt_path = UiKit.field(this, "", 120, 53, 400, true);
        btn_choose = UiKit.button(this, "Choose File", 530, 52, 110);
        btn_hash = UiKit.button(this, "File Hash", 120, 92, 110);
        btn_save = UiKit.button(this, "Save Hash", 240, 92, 110);
        btn_verify = UiKit.button(this, "Verify Hash", 360, 92, 120);
        UiKit.label(this, "SHA-256:", 20, 138, 100, 22);
        txt_hash = UiKit.field(this, "", 120, 135, 520, false);
        txt_hash.setFont(new java.awt.Font("Monospaced", 0, 12));
        UiKit.label(this, "Kết quả:", 20, 180, 100, 22);
        lbl_result = UiKit.label(this, "", 120, 172, 300, 41);
        lbl_result.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
        lbl_status = UiKit.label(this, "Bấm Choose File để chọn tệp.", 120, 225, 520, 36);
        btn_choose.addActionListener(evt -> btn_chooseActionPerformed(evt));
        btn_hash.addActionListener(evt -> btn_hashActionPerformed(evt));
        btn_save.addActionListener(evt -> btn_saveActionPerformed(evt));
        btn_verify.addActionListener(evt -> btn_verifyActionPerformed(evt));
    }

    /** Tệp đang chọn; báo lỗi nếu ô đường dẫn trống. */
    private Path selectedFile() {
        if (txt_path.getText().isBlank()) {
            throw new IllegalStateException("Hãy bấm Choose File để chọn tệp.");
        }
        return Path.of(txt_path.getText().trim());
    }

    private void btn_chooseActionPerformed(java.awt.event.ActionEvent evt) {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            txt_path.setText(chooser.getSelectedFile().getAbsolutePath());
            txt_hash.setText("");
            lbl_result.setText("");
        }
    }

    private void btn_hashActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            Path file = selectedFile();
            String hash = FileHashUtil.sha256(file);
            txt_hash.setText(hash);
            lbl_status.setText("<html>Đã băm tệp " + file.getFileName() + ". "
                    + HistoryDao.tryInsertDigest("SHA-256", "FILE", file.getFileName().toString(), hash) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            Path side = FileHashUtil.saveHash(selectedFile());
            lbl_status.setText("<html>Đã lưu " + side + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_verifyActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            boolean ok = FileHashUtil.verify(selectedFile());
            lbl_result.setText(ok ? "MATCH" : "MISMATCH");
            lbl_result.setForeground(ok ? new java.awt.Color(0, 128, 0) : java.awt.Color.RED);
            lbl_status.setText(ok ? "Tệp KHÔNG bị thay đổi so với lúc Save Hash." : "Tệp ĐÃ BỊ THAY ĐỔI so với lúc Save Hash!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_FileHash().setVisible(true));
    }
}
