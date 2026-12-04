package week_02;

/** Hiện 50 dòng mới nhất của dbo.crypto_history trên JTable. */
public class frm_LichSu extends javax.swing.JFrame {

    private javax.swing.JTable tbl_history;
    private javax.swing.JButton btn_refresh;
    private javax.swing.JLabel lbl_status;

    public frm_LichSu() {
        initComponents();
        setLocationRelativeTo(null);
        tbl_history.setModel(HistoryDao.emptyModel());
        loadData();
    }

    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Lịch sử thao tác (SQL Server)");
        getContentPane().setLayout(null);

        javax.swing.JLabel title = new javax.swing.JLabel("LỊCH SỬ THAO TÁC - BẢNG DBO.CRYPTO_HISTORY");
        title.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 18));
        title.setBounds(20, 12, 860, 34);
        getContentPane().add(title);

        tbl_history = new javax.swing.JTable();
        javax.swing.JScrollPane sp = new javax.swing.JScrollPane(tbl_history);
        sp.setBounds(20, 54, 860, 260);
        getContentPane().add(sp);

        btn_refresh = new javax.swing.JButton("Tải lại");
        btn_refresh.setBounds(20, 326, 110, 30);
        btn_refresh.addActionListener(evt -> btn_refreshActionPerformed(evt));
        getContentPane().add(btn_refresh);

        lbl_status = new javax.swing.JLabel("Đang tải...");
        lbl_status.setBounds(140, 330, 740, 22);
        getContentPane().add(lbl_status);

        getContentPane().setPreferredSize(new java.awt.Dimension(900, 372));
        pack();
    }

    /** Đọc 50 dòng mới nhất từ SQL Server và hiện lên JTable. */
    private void loadData() {
        try {
            tbl_history.setModel(HistoryDao.loadLatest(50));
            lbl_status.setText("Đã tải " + tbl_history.getRowCount() + " dòng mới nhất từ dbo.crypto_history.");
        } catch (java.sql.SQLException ex) {
            lbl_status.setText("Không đọc được lịch sử: " + ex.getMessage());
        }
    }

    private void btn_refreshActionPerformed(java.awt.event.ActionEvent evt) {
        loadData();
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_LichSu().setVisible(true));
    }
}
