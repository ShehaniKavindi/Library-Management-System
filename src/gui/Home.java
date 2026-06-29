package gui;

import com.formdev.flatlaf.FlatLightLaf;
import java.awt.CardLayout;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.TimerTask;
import panels.AuthorsPanel;
import panels.BackupPanel;
import panels.BooksPanel;
import panels.CategoryPanel;
import panels.CollectFinePanel;
import panels.DashboardPanel;
import panels.IssueBookPanel;
import panels.MembersPanel;
import panels.PublishersPanel;
import panels.ReturnBookPanel;
import panels.StaffPanel;


public class Home extends javax.swing.JFrame {
    
    private DashboardPanel dashboardPanel;

    public Home() {
        initComponents();
        setLocationRelativeTo(null);
        
        new java.util.Timer().scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy | HH:mm:ss");
                LocalDateTime now = LocalDateTime.now();
                DateTimeLabel.setText(now.format(formatter));
            }
        }, 0, 1000);
        
        loadPanels();
    }

    private void loadPanels(){
        
        CardLayout cardLayout = new CardLayout();
        MainContent.setLayout(cardLayout);

        MainContent.add(new DashboardPanel(), "dashboard");
        MainContent.add(new BooksPanel(), "books");
        MainContent.add(new AuthorsPanel(), "authors");
        MainContent.add(new PublishersPanel(), "publishers");
        MainContent.add(new CategoryPanel(), "categories");
        MainContent.add(new MembersPanel(), "members");
        MainContent.add(new IssueBookPanel(), "issuebooks");
        MainContent.add(new ReturnBookPanel(), "returnbooks");
        MainContent.add(new CollectFinePanel(), "collectfines");
        MainContent.add(new StaffPanel(), "staff");
        MainContent.add(new BackupPanel(), "backup");
        
        cardLayout.show(MainContent, "dashboard");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        DateTimeLabel = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        MainContent = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        IssueBookBtn = new javax.swing.JButton();
        BooksBtn = new javax.swing.JButton();
        MembersBtn = new javax.swing.JButton();
        PublishersBtn = new javax.swing.JButton();
        AuthorsBtn = new javax.swing.JButton();
        FinesBtn = new javax.swing.JButton();
        ReturnBookBtn = new javax.swing.JButton();
        CategoriesBtn = new javax.swing.JButton();
        DashboardBtn = new javax.swing.JButton();
        StaffBtn = new javax.swing.JButton();
        BackupBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Library Management System");

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(1366, 768));

        jPanel2.setBackground(new java.awt.Color(47, 52, 55));
        jPanel2.setFocusable(false);

        DateTimeLabel.setFont(new java.awt.Font("Verdana", 0, 13)); // NOI18N
        DateTimeLabel.setForeground(new java.awt.Color(244, 245, 245));

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 13)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(244, 245, 245));
        jLabel2.setText("Riverside Public Library");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(DateTimeLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19))
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel2Layout.createSequentialGroup()
                    .addGap(24, 24, 24)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(1119, Short.MAX_VALUE)))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(DateTimeLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 23, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel2Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 23, Short.MAX_VALUE)
                    .addContainerGap()))
        );

        MainContent.setFocusable(false);
        MainContent.setLayout(new java.awt.CardLayout());

        jLabel3.setFont(new java.awt.Font("Verdana", 0, 13)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(92, 98, 102));
        jLabel3.setText("CATALOG");
        jLabel3.setEnabled(false);

        jLabel4.setFont(new java.awt.Font("Verdana", 0, 13)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(92, 98, 102));
        jLabel4.setText("MEMBERSHIP");
        jLabel4.setEnabled(false);

        jLabel5.setFont(new java.awt.Font("Verdana", 0, 13)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(92, 98, 102));
        jLabel5.setText("CIRCULATION");
        jLabel5.setEnabled(false);

        jLabel6.setFont(new java.awt.Font("Verdana", 0, 13)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(92, 98, 102));
        jLabel6.setText("ADMIN");
        jLabel6.setEnabled(false);

        IssueBookBtn.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        IssueBookBtn.setForeground(new java.awt.Color(33, 38, 42));
        IssueBookBtn.setText("      Issue Book");
        IssueBookBtn.setBorder(null);
        IssueBookBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        IssueBookBtn.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        IssueBookBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                IssueBookBtnActionPerformed(evt);
            }
        });

        BooksBtn.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        BooksBtn.setForeground(new java.awt.Color(33, 38, 42));
        BooksBtn.setText("      Books");
        BooksBtn.setBorder(null);
        BooksBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BooksBtn.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        BooksBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BooksBtnActionPerformed(evt);
            }
        });

        MembersBtn.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        MembersBtn.setForeground(new java.awt.Color(33, 38, 42));
        MembersBtn.setText("      Members");
        MembersBtn.setBorder(null);
        MembersBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MembersBtn.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        MembersBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MembersBtnActionPerformed(evt);
            }
        });

        PublishersBtn.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        PublishersBtn.setForeground(new java.awt.Color(33, 38, 42));
        PublishersBtn.setText("      Publishers");
        PublishersBtn.setBorder(null);
        PublishersBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        PublishersBtn.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        PublishersBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PublishersBtnActionPerformed(evt);
            }
        });

        AuthorsBtn.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        AuthorsBtn.setForeground(new java.awt.Color(33, 38, 42));
        AuthorsBtn.setText("      Authors");
        AuthorsBtn.setBorder(null);
        AuthorsBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        AuthorsBtn.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        AuthorsBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AuthorsBtnActionPerformed(evt);
            }
        });

        FinesBtn.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        FinesBtn.setForeground(new java.awt.Color(33, 38, 42));
        FinesBtn.setText("      Fines");
        FinesBtn.setBorder(null);
        FinesBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        FinesBtn.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        FinesBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FinesBtnActionPerformed(evt);
            }
        });

        ReturnBookBtn.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        ReturnBookBtn.setForeground(new java.awt.Color(33, 38, 42));
        ReturnBookBtn.setText("      Return Book");
        ReturnBookBtn.setBorder(null);
        ReturnBookBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ReturnBookBtn.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        ReturnBookBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ReturnBookBtnActionPerformed(evt);
            }
        });

        CategoriesBtn.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        CategoriesBtn.setForeground(new java.awt.Color(33, 38, 42));
        CategoriesBtn.setText("      Categories");
        CategoriesBtn.setBorder(null);
        CategoriesBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        CategoriesBtn.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        CategoriesBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CategoriesBtnActionPerformed(evt);
            }
        });

        DashboardBtn.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        DashboardBtn.setForeground(new java.awt.Color(33, 38, 42));
        DashboardBtn.setText("      Dashboard");
        DashboardBtn.setBorder(null);
        DashboardBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        DashboardBtn.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        DashboardBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DashboardBtnActionPerformed(evt);
            }
        });

        StaffBtn.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        StaffBtn.setForeground(new java.awt.Color(33, 38, 42));
        StaffBtn.setText("      Staff Members");
        StaffBtn.setBorder(null);
        StaffBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        StaffBtn.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        StaffBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                StaffBtnActionPerformed(evt);
            }
        });

        BackupBtn.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        BackupBtn.setForeground(new java.awt.Color(33, 38, 42));
        BackupBtn.setText("      Backup");
        BackupBtn.setBorder(null);
        BackupBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BackupBtn.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        BackupBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackupBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(17, 17, 17)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING)))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(FinesBtn, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(IssueBookBtn, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(MembersBtn, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(PublishersBtn, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(CategoriesBtn, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 256, Short.MAX_VALUE)
                                .addComponent(AuthorsBtn, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(BooksBtn, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(DashboardBtn, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(ReturnBookBtn, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 259, Short.MAX_VALUE)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                    .addGap(17, 17, 17)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(StaffBtn, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 259, Short.MAX_VALUE)
                                .addComponent(BackupBtn, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(MainContent, javax.swing.GroupLayout.PREFERRED_SIZE, 1180, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 0, 0))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(DashboardBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BooksBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(AuthorsBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(CategoriesBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(7, 7, 7)
                        .addComponent(PublishersBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(MembersBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(IssueBookBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(ReturnBookBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(FinesBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(StaffBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BackupBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(164, Short.MAX_VALUE))
                    .addComponent(MainContent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1448, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 808, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ReturnBookBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ReturnBookBtnActionPerformed
        CardLayout cl = (CardLayout) MainContent.getLayout();
        cl.show(MainContent, "returnbooks");
    }//GEN-LAST:event_ReturnBookBtnActionPerformed

    private void MembersBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MembersBtnActionPerformed
        CardLayout cl = (CardLayout) MainContent.getLayout();
        cl.show(MainContent, "members");
    }//GEN-LAST:event_MembersBtnActionPerformed

    private void AuthorsBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AuthorsBtnActionPerformed
        CardLayout cl = (CardLayout) MainContent.getLayout();
        cl.show(MainContent, "authors");
    }//GEN-LAST:event_AuthorsBtnActionPerformed

    private void PublishersBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PublishersBtnActionPerformed
        CardLayout cl = (CardLayout) MainContent.getLayout();
        cl.show(MainContent, "publishers");
    }//GEN-LAST:event_PublishersBtnActionPerformed

    private void IssueBookBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IssueBookBtnActionPerformed
        CardLayout cl = (CardLayout) MainContent.getLayout();
        cl.show(MainContent, "issuebooks");
    }//GEN-LAST:event_IssueBookBtnActionPerformed

    private void FinesBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FinesBtnActionPerformed
        CardLayout cl = (CardLayout) MainContent.getLayout();
        cl.show(MainContent, "collectfines");
    }//GEN-LAST:event_FinesBtnActionPerformed

    private void StaffBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_StaffBtnActionPerformed
        CardLayout cl = (CardLayout) MainContent.getLayout();
        cl.show(MainContent, "staff");
    }//GEN-LAST:event_StaffBtnActionPerformed

    private void BackupBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackupBtnActionPerformed
        CardLayout cl = (CardLayout) MainContent.getLayout();
        cl.show(MainContent, "backup");
    }//GEN-LAST:event_BackupBtnActionPerformed

    private void DashboardBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DashboardBtnActionPerformed
        CardLayout cl = (CardLayout) MainContent.getLayout();
        cl.show(MainContent, "dashboard");
    }//GEN-LAST:event_DashboardBtnActionPerformed

    private void CategoriesBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CategoriesBtnActionPerformed
        CardLayout cl = (CardLayout) MainContent.getLayout();
        cl.show(MainContent, "categories");
    }//GEN-LAST:event_CategoriesBtnActionPerformed

    private void BooksBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BooksBtnActionPerformed
        CardLayout cl = (CardLayout) MainContent.getLayout();
        cl.show(MainContent, "books");
    }//GEN-LAST:event_BooksBtnActionPerformed

 
    public static void main(String args[]) {
        
        FlatLightLaf.setup();

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Home().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AuthorsBtn;
    private javax.swing.JButton BackupBtn;
    private javax.swing.JButton BooksBtn;
    private javax.swing.JButton CategoriesBtn;
    private javax.swing.JButton DashboardBtn;
    private javax.swing.JLabel DateTimeLabel;
    private javax.swing.JButton FinesBtn;
    private javax.swing.JButton IssueBookBtn;
    private javax.swing.JPanel MainContent;
    private javax.swing.JButton MembersBtn;
    private javax.swing.JButton PublishersBtn;
    private javax.swing.JButton ReturnBookBtn;
    private javax.swing.JButton StaffBtn;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    // End of variables declaration//GEN-END:variables
}
