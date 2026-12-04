package week_02;

/** Hiện 50 dòng mới nhất của dbo.crypto_history trên JTable. */
public class frm_LichSu extends javax.swing.JFrame {


    public frm_LichSu() {
        initComponents();
        setLocationRelativeTo(null);
        tbl_history.setModel(HistoryDao.emptyModel());
        loadData();
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_history = new javax.swing.JTable();
        btn_refresh = new javax.swing.JButton();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Lịch sử thao tác (SQL Server)");
        setPreferredSize(new java.awt.Dimension(916, 411));
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 18));
        jLabel1.setText("LỊCH SỬ THAO TÁC - BẢNG DBO.CRYPTO_HISTORY");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(20, 12, 860, 34);


        jScrollPane1.setViewportView(tbl_history);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(20, 54, 860, 260);

        btn_refresh.setText("Tải lại");
        btn_refresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_refreshActionPerformed(evt);
            }
        });
        getContentPane().add(btn_refresh);
        btn_refresh.setBounds(20, 326, 110, 30);

        lbl_status.setText("Đang tải...");
        getContentPane().add(lbl_status);
        lbl_status.setBounds(140, 330, 740, 22);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /** Đọc 50 dòng mới nhất từ SQL Server và hiện lên JTable. */
    private void loadData() {
        try {
            tbl_history.setModel(HistoryDao.loadLatest(50));
            lbl_status.setText("Đã tải " + tbl_history.getRowCount() + " dòng mới nhất từ dbo.crypto_history.");
        } catch (java.sql.SQLException ex) {
            lbl_status.setText("Không đọc được lịch sử: " + ex.getMessage());
        }
    }

    private void btn_refreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_refreshActionPerformed
        loadData();
    }//GEN-LAST:event_btn_refreshActionPerformed

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_LichSu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_refresh;
    private javax.swing.JLabel jLabel1, lbl_status;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tbl_history;
    // End of variables declaration//GEN-END:variables
}
