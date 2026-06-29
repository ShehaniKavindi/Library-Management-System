
package panels;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;


public class BackupPanel extends javax.swing.JPanel {

private static final org.apache.logging.log4j.Logger logger = 
    org.apache.logging.log4j.LogManager.getLogger(BackupPanel.class);

    public BackupPanel() {
        initComponents();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        BackupBtn = new javax.swing.JButton();
        RestoreBtn = new javax.swing.JButton();

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel1.setText("Backup & Restore");

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(92, 98, 102));
        jLabel2.setText("Backup the database or restore from a previous backup file");

        BackupBtn.setBackground(new java.awt.Color(47, 52, 55));
        BackupBtn.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        BackupBtn.setForeground(new java.awt.Color(244, 245, 245));
        BackupBtn.setText("Backup Database");
        BackupBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackupBtnActionPerformed(evt);
            }
        });

        RestoreBtn.setBackground(new java.awt.Color(47, 52, 55));
        RestoreBtn.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        RestoreBtn.setForeground(new java.awt.Color(244, 245, 245));
        RestoreBtn.setText("Restore Database");
        RestoreBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RestoreBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 337, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(113, 113, 113)
                        .addComponent(BackupBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 284, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(40, 40, 40)
                        .addComponent(RestoreBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 284, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(303, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(95, 95, 95)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BackupBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(RestoreBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(237, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void BackupBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackupBtnActionPerformed
        try {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setSelectedFile(new java.io.File("library_backup_"
                    + java.time.LocalDate.now() + ".sql"));
            int option = fileChooser.showSaveDialog(this);
            if (option != JFileChooser.APPROVE_OPTION) {
                return;
            }

            String filePath = fileChooser.getSelectedFile().getAbsolutePath();

            String[] command = {
                "cmd", "/c", "mysqldump",
                "-u", "root",
                "-p06dracilla28?",
                "library_management_system",
                "--result-file=" + filePath
            };

            Process process = Runtime.getRuntime().exec(command);
            int exitCode = process.waitFor();

            if (exitCode == 0) {
                JOptionPane.showMessageDialog(this,
                        "Backup saved successfully!\n" + filePath,
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Database backup completed — " + filePath);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Backup failed!", "Error", JOptionPane.ERROR_MESSAGE);
                logger.error("Database backup failed");
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_BackupBtnActionPerformed

    private void RestoreBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RestoreBtnActionPerformed
        try {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
                    "SQL Files", "sql"));
            int option = fileChooser.showOpenDialog(this);
            if (option != JFileChooser.APPROVE_OPTION) {
                return;
            }

            String filePath = fileChooser.getSelectedFile().getAbsolutePath();

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to restore?\nThis will overwrite current data!",
                    "Confirm Restore", JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            String[] command = {
                "cmd", "/c", "mysql",
                "-u", "root",
                "-p06dracilla28?",
                "library_management_system"
            };

            Process process = Runtime.getRuntime().exec(command);

            java.io.OutputStream os = process.getOutputStream();
            java.io.FileInputStream fis = new java.io.FileInputStream(filePath);
            byte[] buffer = new byte[1024];
            int len;
            while ((len = fis.read(buffer)) != -1) {
                os.write(buffer, 0, len);
            }
            fis.close();
            os.close();

            int exitCode = process.waitFor();

            if (exitCode == 0) {
                JOptionPane.showMessageDialog(this,
                        "Database restored successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Database restored from — " + filePath);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Restore failed!", "Error", JOptionPane.ERROR_MESSAGE);
                
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_RestoreBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BackupBtn;
    private javax.swing.JButton RestoreBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    // End of variables declaration//GEN-END:variables
}
