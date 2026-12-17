 
package kutuphane;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author Ecrin Erva
 */
public class OgrenciEkrani extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(OgrenciEkrani.class.getName());

     
public OgrenciEkrani() {
    initComponents();
    tabloyuGuncelle();

    setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);

    addWindowListener(new java.awt.event.WindowAdapter() {
        @Override
        public void windowClosed(java.awt.event.WindowEvent e) {
            AnaEkran.anaEkran.setVisible(true);
            AnaEkran.anaEkran.sayilariGuncelle();
        }
    });
}
   
private void tabloyuGuncelle() {

    DefaultTableModel model =
        (DefaultTableModel) tblOgrenciler.getModel();

    model.setRowCount(0);

    for (Ogrenci ogrenci : AnaEkran.ogrenciler) {
        model.addRow(new Object[]{
            ogrenci.getOgrenciNo(),
            ogrenci.getAd(),
            ogrenci.getSoyad()
        });
    }
}
     
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtAd = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtSoyad = new javax.swing.JTextField();
        txtOgrenciNo = new javax.swing.JTextField();
        btnOgrenciEkle = new javax.swing.JButton();
        btnOgrenciSil = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblOgrenciler = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setBackground(new java.awt.Color(204, 204, 204));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        jLabel1.setText("ÖĞRENCİ İŞLEMLERİ");
        jLabel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jLabel1.setOpaque(true);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel2.setText("Öğrenci No:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel3.setText("Ad:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel4.setText("Soyad:");

        txtSoyad.addActionListener(this::txtSoyadActionPerformed);

        btnOgrenciEkle.setBackground(new java.awt.Color(204, 0, 51));
        btnOgrenciEkle.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnOgrenciEkle.setForeground(new java.awt.Color(255, 255, 255));
        btnOgrenciEkle.setText("Öğrenci Ekle");
        btnOgrenciEkle.addActionListener(this::btnOgrenciEkleActionPerformed);

        btnOgrenciSil.setBackground(new java.awt.Color(204, 0, 51));
        btnOgrenciSil.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnOgrenciSil.setForeground(new java.awt.Color(255, 255, 255));
        btnOgrenciSil.setText("Öğrenci Sil");
        btnOgrenciSil.addActionListener(this::btnOgrenciSilActionPerformed);

        tblOgrenciler.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        tblOgrenciler.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Öğrenci No", "Ad", "Soyad"
            }
        ));
        jScrollPane2.setViewportView(tblOgrenciler);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("Kayıtlı Öğrenciler");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnOgrenciEkle)
                            .addComponent(btnOgrenciSil, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(63, 63, 63))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(txtOgrenciNo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 151, Short.MAX_VALUE)
                                .addComponent(txtAd, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtSoyad, javax.swing.GroupLayout.Alignment.LEADING)))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 472, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtOgrenciNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(9, 9, 9)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(btnOgrenciEkle))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtAd, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(btnOgrenciSil))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtSoyad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 477, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtSoyadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSoyadActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSoyadActionPerformed

    private void btnOgrenciEkleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOgrenciEkleActionPerformed
String no = txtOgrenciNo.getText().trim();
String ad = txtAd.getText().trim();
String soyad = txtSoyad.getText().trim();

if (no.isEmpty() || ad.isEmpty() || soyad.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Lütfen tüm alanları doldurun!");
    return;
}

for (Ogrenci ogrenci : AnaEkran.ogrenciler) {
    if (ogrenci.getOgrenciNo().equals(no)) {
        JOptionPane.showMessageDialog(this, "Bu öğrenci zaten kayıtlı!");
        return;
    }
}

Ogrenci yeniOgrenci = new Ogrenci(no, ad, soyad);
AnaEkran.ogrenciler.add(yeniOgrenci);

tabloyuGuncelle();

txtOgrenciNo.setText("");
txtAd.setText("");
txtSoyad.setText("");

JOptionPane.showMessageDialog(this, "Öğrenci başarıyla eklendi!");        // TODO add your handling code here:
    }//GEN-LAST:event_btnOgrenciEkleActionPerformed

    private void btnOgrenciSilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOgrenciSilActionPerformed
String no = txtOgrenciNo.getText().trim();

if (no.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Öğrenci numarasını girin!");
    return;
}

boolean bulundu = false;

for (int i = 0; i < AnaEkran.ogrenciler.size(); i++) {
    if (AnaEkran.ogrenciler.get(i).getOgrenciNo().equals(no)) {
        AnaEkran.ogrenciler.remove(i);
        bulundu = true;
        break;
    }
}

if (bulundu) {
    tabloyuGuncelle();
    JOptionPane.showMessageDialog(this, "Öğrenci silindi!");
} else {
    JOptionPane.showMessageDialog(this, "Öğrenci bulunamadı!");
}        // TODO add your handling code here:
    }//GEN-LAST:event_btnOgrenciSilActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new OgrenciEkrani().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnOgrenciEkle;
    private javax.swing.JButton btnOgrenciSil;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable tblOgrenciler;
    private javax.swing.JTextField txtAd;
    private javax.swing.JTextField txtOgrenciNo;
    private javax.swing.JTextField txtSoyad;
    // End of variables declaration//GEN-END:variables
}
