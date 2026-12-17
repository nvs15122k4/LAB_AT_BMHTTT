package week_05;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

public class frm_LichSu extends javax.swing.JFrame {

    private JTable tbl_history;
    private JButton btn_refresh;
    private JLabel lbl_status;

    public frm_LichSu() {
        initComponents();
        setLocationRelativeTo(null);
        tbl_history.setModel(HistoryDao.emptyModel());
        loadData();
    }

    private void initComponents() {
        UiKit.frame(this, "Lịch sử thao tác (SQL Server)", 800, 400, true);
        UiKit.title(this, "LỊCH SỬ THAO TÁC - BẢNG DBO.HASHHISTORY", 20, 10, 760);
        tbl_history = new JTable();
        JScrollPane sp = new JScrollPane(tbl_history);
        sp.setBounds(20, 54, 760, 260);
        add(sp);
        btn_refresh = UiKit.button(this, "Tải lại", 20, 324, 110);
        lbl_status = UiKit.label(this, "Đang tải...", 140, 328, 640, 22);
        btn_refresh.addActionListener(evt -> loadData());
    }

    /** Đọc 50 dòng mới nhất từ SQL Server và hiện lên JTable. */
    private void loadData() {
        try {
            tbl_history.setModel(HistoryDao.loadLatest(50));
            int[] w = {40, 150, 80, 60, 110, 320};
            for (int i = 0; i < w.length; i++) {
                tbl_history.getColumnModel().getColumn(i).setPreferredWidth(w[i]);
            }
            lbl_status.setText("Đã tải " + tbl_history.getRowCount() + " dòng mới nhất từ dbo.HashHistory.");
        } catch (java.sql.SQLException ex) {
            lbl_status.setText("Không đọc được lịch sử: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_LichSu().setVisible(true));
    }
}
