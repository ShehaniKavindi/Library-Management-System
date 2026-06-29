
package panels;

import gui.AddMember;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRTableModelDataSource;
import net.sf.jasperreports.view.JasperViewer;


public class MembersPanel extends javax.swing.JPanel {


    public MembersPanel() {
        initComponents();
        setColumnSizes();
        loadMembers();
    }

    private void setColumnSizes() {
        TableColumnModel columnModel = MemberTable.getColumnModel();

        columnModel.getColumn(0).setPreferredWidth(50);
        columnModel.getColumn(1).setPreferredWidth(150);
        columnModel.getColumn(2).setPreferredWidth(150);
        columnModel.getColumn(3).setPreferredWidth(130);
        columnModel.getColumn(4).setPreferredWidth(200);
        columnModel.getColumn(5).setPreferredWidth(80);
        columnModel.getColumn(6).setPreferredWidth(80);
    }
    
    private void searchMembers(String keyword) {
        try (Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/library_management_system", "root", "06dracilla28?")) {

            String sql = "SELECT m.member_id, m.full_name, m.email, m.phone, m.address, "
                       + "s.status_name AS status, m.registered_date "
                       + "FROM members m JOIN status s ON m.status_id = s.status_id "
                       + "WHERE m.full_name LIKE ? OR m.email LIKE ? "
                       + "OR m.phone LIKE ? OR s.status_name LIKE ? "
                       + "ORDER BY m.member_id ASC";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ps.setString(3, "%" + keyword + "%");
            ps.setString(4, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();

            DefaultTableModel model = (DefaultTableModel) MemberTable.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("member_id"),
                    rs.getString("full_name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("address"),
                    rs.getString("status"),
                    rs.getString("registered_date")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadMembers() {
        try(Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/library_management_system", "root", "06dracilla28?")){
            String sql = "SELECT m.member_id, m.full_name, m.email, m.phone, m.address, s.status_name AS status, m.registered_date"
                        + "  FROM members m JOIN status s ON m.status_id = s.status_id ORDER BY m.member_id ASC";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            DefaultTableModel model = (DefaultTableModel) MemberTable.getModel();
            model.setRowCount(0);
            
            while(rs.next()){
                Vector<String> data = new Vector<>();
                data.add(rs.getString("member_id"));
                data.add(rs.getString("full_name"));
                data.add(rs.getString("email"));
                data.add(rs.getString("phone"));
                data.add(rs.getString("address"));
                data.add(rs.getString("status"));
                data.add(rs.getString("registered_date"));
                
                model.addRow(data);
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        SearchField = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        MemberTable = new javax.swing.JTable();
        AddMemberBtn = new javax.swing.JButton();
        ExportMembersBtn = new javax.swing.JButton();
        SearchBtn = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel1.setText("Members");

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(92, 98, 102));
        jLabel2.setText("Manage Members records");

        jPanel2.setBackground(new java.awt.Color(244, 245, 245));

        SearchField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SearchFieldActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(SearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 887, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 25, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(SearchField, javax.swing.GroupLayout.DEFAULT_SIZE, 39, Short.MAX_VALUE)
                .addContainerGap())
        );

        MemberTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Fullname", "Email", "Phone", "Address", "Status", "Registered Date"
            }
        ));
        MemberTable.setRowHeight(30);
        MemberTable.setShowHorizontalLines(true);
        MemberTable.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(MemberTable);

        AddMemberBtn.setBackground(new java.awt.Color(47, 52, 55));
        AddMemberBtn.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        AddMemberBtn.setForeground(new java.awt.Color(244, 245, 245));
        AddMemberBtn.setText("Add Member");
        AddMemberBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddMemberBtnActionPerformed(evt);
            }
        });

        ExportMembersBtn.setBackground(new java.awt.Color(47, 52, 55));
        ExportMembersBtn.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        ExportMembersBtn.setForeground(new java.awt.Color(244, 245, 245));
        ExportMembersBtn.setText("Export");
        ExportMembersBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ExportMembersBtnActionPerformed(evt);
            }
        });

        SearchBtn.setBackground(new java.awt.Color(47, 52, 55));
        SearchBtn.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        SearchBtn.setForeground(new java.awt.Color(244, 245, 245));
        SearchBtn.setText("Search");
        SearchBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SearchBtnActionPerformed(evt);
            }
        });

        jButton1.setText("Block/ Unblock");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(805, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(ExportMembersBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(260, 260, 260))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(SearchBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton1)
                        .addGap(28, 28, 28))))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jScrollPane1)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 686, Short.MAX_VALUE)
                            .addComponent(AddMemberBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(ExportMembersBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(SearchBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(187, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(21, 21, 21)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(AddMemberBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jLabel1)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGap(17, 17, 17)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 155, Short.MAX_VALUE)
                    .addContainerGap()))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void SearchFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SearchFieldActionPerformed

    private void AddMemberBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddMemberBtnActionPerformed
        AddMemberBtn.addActionListener(e -> {
            AddMember addMember = new AddMember();
            addMember.setVisible(true);
        });
    }//GEN-LAST:event_AddMemberBtnActionPerformed

    private void ExportMembersBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ExportMembersBtnActionPerformed
        try {
            
            InputStream report = getClass().getClassLoader().getResourceAsStream("reports/members.jasper");

            if (report == null) {
                JOptionPane.showMessageDialog(this, "members.jasper NOT FOUND");
                return;
            }

            JRTableModelDataSource ds = new JRTableModelDataSource(MemberTable.getModel());

            Map<String, Object> params = new HashMap<>();

            JasperPrint print = JasperFillManager.fillReport(report, params, ds);

            
            JasperViewer.viewReport(print, false);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, e.getMessage());
        }

    }//GEN-LAST:event_ExportMembersBtnActionPerformed

    private void SearchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchBtnActionPerformed
        String keyword = SearchField.getText().trim();
        if (keyword.isEmpty()) {
            loadMembers();
            return;
        }
        searchMembers(keyword);
    }//GEN-LAST:event_SearchBtnActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        int row = MemberTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a member.");
            return;
        }

        int memberId = Integer.parseInt(MemberTable.getValueAt(row, 0).toString());
        String name = MemberTable.getValueAt(row, 1).toString();
        String status = MemberTable.getValueAt(row, 5).toString();

        int newStatusId;
        String action;

        if (status.equalsIgnoreCase("Suspended")) {
            newStatusId = 1; // Active
            action = "unblock";
        } else {
            newStatusId = 3; // Suspended
            action = "block";
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to " + action + " " + name + "?",
            "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        try (Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/library_management_system", "root", "06dracilla28?")) {

            PreparedStatement ps = con.prepareStatement(
                "UPDATE members SET status_id = ? WHERE member_id = ?");
            ps.setInt(1, newStatusId);
            ps.setInt(2, memberId);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, name + " " + action + "ed successfully!");
            loadMembers();

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddMemberBtn;
    private javax.swing.JButton ExportMembersBtn;
    private javax.swing.JTable MemberTable;
    private javax.swing.JButton SearchBtn;
    private javax.swing.JTextField SearchField;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
