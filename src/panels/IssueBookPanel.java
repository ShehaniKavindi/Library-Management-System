
package panels;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import javax.swing.JOptionPane;

public class IssueBookPanel extends javax.swing.JPanel {
    
    private static final org.apache.logging.log4j.Logger logger = 
    org.apache.logging.log4j.LogManager.getLogger(IssueBookPanel.class);

    public IssueBookPanel() {
        initComponents();
        loadDates();
    }

    private void loadDates(){
        java.sql.Date issueDate = new java.sql.Date(System.currentTimeMillis());
        
        LocalDate dueLocalDate = issueDate.toLocalDate().plusDays(14);
        java.sql.Date dueDate = java.sql.Date.valueOf(dueLocalDate);
        
        IssueDateField.setText(issueDate.toString());
        DueDateField.setText(dueDate.toString());
    }
    
    private void clearForm() {
        BookSearchField.setText("");
        BookIDField.setText("");
        TitleField.setText("");
        AuthorField.setText("");
        BarcodeField.setText("");
        BookStatusField.setText("");

        MemberSearchField.setText("");
        MemberIDField.setText("");
        FullnameField.setText("");
        PhoneField.setText("");
        ActiveLoansField.setText("");
        FinesField.setText("");
        StatusField.setText("");
                
        TitleField1.setText("");
        FullnameField1.setText("");
        
        BookSearchField.requestFocus();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        MemberSearchField = new javax.swing.JTextField();
        SearchMemberBtn = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel7 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator3 = new javax.swing.JSeparator();
        jSeparator4 = new javax.swing.JSeparator();
        jSeparator5 = new javax.swing.JSeparator();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        MemberIDField = new javax.swing.JTextField();
        FullnameField = new javax.swing.JTextField();
        PhoneField = new javax.swing.JTextField();
        ActiveLoansField = new javax.swing.JTextField();
        FinesField = new javax.swing.JTextField();
        StatusField = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        BookSearchField = new javax.swing.JTextField();
        SearchBookBtn = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jSeparator6 = new javax.swing.JSeparator();
        jLabel13 = new javax.swing.JLabel();
        jSeparator7 = new javax.swing.JSeparator();
        jSeparator8 = new javax.swing.JSeparator();
        jSeparator9 = new javax.swing.JSeparator();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        BookIDField = new javax.swing.JTextField();
        TitleField = new javax.swing.JTextField();
        AuthorField = new javax.swing.JTextField();
        BarcodeField = new javax.swing.JTextField();
        BookStatusField = new javax.swing.JTextField();
        jPanel6 = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        DueDateField = new javax.swing.JTextField();
        IssueDateField = new javax.swing.JTextField();
        jPanel7 = new javax.swing.JPanel();
        jLabel21 = new javax.swing.JLabel();
        FullnameField1 = new javax.swing.JTextField();
        TitleField1 = new javax.swing.JTextField();
        jLabel22 = new javax.swing.JLabel();
        ConfirmIssueBtn = new javax.swing.JButton();
        ClearBtn = new javax.swing.JButton();

        setBackground(new java.awt.Color(244, 245, 245));

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel1.setText("Issue Book");

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(92, 98, 102));
        jLabel2.setText("Issue a book to a registered library member");

        jPanel1.setBackground(new java.awt.Color(244, 245, 245));
        jPanel1.setLayout(new java.awt.GridLayout(1, 0, 30, 10));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel3.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel3.setText("Member Details");

        jLabel5.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(92, 98, 102));
        jLabel5.setText("search member by Member ID or Full name");

        MemberSearchField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MemberSearchFieldActionPerformed(evt);
            }
        });

        SearchMemberBtn.setBackground(new java.awt.Color(47, 52, 55));
        SearchMemberBtn.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        SearchMemberBtn.setForeground(new java.awt.Color(244, 245, 245));
        SearchMemberBtn.setText("search");
        SearchMemberBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SearchMemberBtnActionPerformed(evt);
            }
        });

        jPanel4.setBackground(new java.awt.Color(244, 245, 245));
        jPanel4.setForeground(new java.awt.Color(244, 245, 245));

        jLabel7.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(92, 98, 102));
        jLabel7.setText("Member ID");

        jLabel8.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(92, 98, 102));
        jLabel8.setText("Phone");

        jLabel9.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(92, 98, 102));
        jLabel9.setText("Fullname");

        jLabel11.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(92, 98, 102));
        jLabel11.setText("Active Loans");

        jLabel10.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(92, 98, 102));
        jLabel10.setText("Unpaid Fines");

        jLabel12.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(92, 98, 102));
        jLabel12.setText("Status");

        MemberIDField.setBackground(new java.awt.Color(244, 245, 245));
        MemberIDField.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        MemberIDField.setForeground(new java.awt.Color(33, 38, 42));
        MemberIDField.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        MemberIDField.setText("-");
        MemberIDField.setBorder(null);
        MemberIDField.setFocusable(false);
        MemberIDField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MemberIDFieldActionPerformed(evt);
            }
        });

        FullnameField.setBackground(new java.awt.Color(244, 245, 245));
        FullnameField.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        FullnameField.setForeground(new java.awt.Color(33, 38, 42));
        FullnameField.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        FullnameField.setText("-");
        FullnameField.setBorder(null);
        FullnameField.setFocusable(false);
        FullnameField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FullnameFieldActionPerformed(evt);
            }
        });

        PhoneField.setBackground(new java.awt.Color(244, 245, 245));
        PhoneField.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        PhoneField.setForeground(new java.awt.Color(33, 38, 42));
        PhoneField.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        PhoneField.setText("-");
        PhoneField.setBorder(null);
        PhoneField.setFocusable(false);
        PhoneField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PhoneFieldActionPerformed(evt);
            }
        });

        ActiveLoansField.setBackground(new java.awt.Color(244, 245, 245));
        ActiveLoansField.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        ActiveLoansField.setForeground(new java.awt.Color(33, 38, 42));
        ActiveLoansField.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        ActiveLoansField.setText("-");
        ActiveLoansField.setBorder(null);
        ActiveLoansField.setFocusable(false);
        ActiveLoansField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ActiveLoansFieldActionPerformed(evt);
            }
        });

        FinesField.setBackground(new java.awt.Color(244, 245, 245));
        FinesField.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        FinesField.setForeground(new java.awt.Color(33, 38, 42));
        FinesField.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        FinesField.setText("-");
        FinesField.setBorder(null);
        FinesField.setFocusable(false);
        FinesField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FinesFieldActionPerformed(evt);
            }
        });

        StatusField.setBackground(new java.awt.Color(244, 245, 245));
        StatusField.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        StatusField.setForeground(new java.awt.Color(33, 38, 42));
        StatusField.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        StatusField.setText("-");
        StatusField.setBorder(null);
        StatusField.setFocusable(false);
        StatusField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                StatusFieldActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 484, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 484, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 484, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 484, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jSeparator5, javax.swing.GroupLayout.PREFERRED_SIZE, 484, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(8, 8, 8)
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(MemberIDField, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(FullnameField, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(15, 15, 15))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel8)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(PhoneField, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(17, 17, 17))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel11)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(ActiveLoansField, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(15, 15, 15))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel10)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(FinesField, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(16, 16, 16))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel12)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(StatusField, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(16, 16, 16))))))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(MemberIDField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(FullnameField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(PhoneField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(ActiveLoansField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(FinesField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(4, 4, 4)
                .addComponent(jSeparator5, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(StatusField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(MemberSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 342, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(SearchMemberBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(26, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(MemberSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SearchMemberBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(12, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel4.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel4.setText("Book Details");

        jLabel6.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(92, 98, 102));
        jLabel6.setText("search book by Barcode, ISBN or Title");

        BookSearchField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BookSearchFieldActionPerformed(evt);
            }
        });

        SearchBookBtn.setBackground(new java.awt.Color(47, 52, 55));
        SearchBookBtn.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        SearchBookBtn.setForeground(new java.awt.Color(244, 245, 245));
        SearchBookBtn.setText("search");
        SearchBookBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SearchBookBtnActionPerformed(evt);
            }
        });

        jPanel5.setBackground(new java.awt.Color(244, 245, 245));
        jPanel5.setForeground(new java.awt.Color(244, 245, 245));

        jLabel13.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(92, 98, 102));
        jLabel13.setText("Book ID");

        jLabel14.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(92, 98, 102));
        jLabel14.setText("Author");

        jLabel15.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(92, 98, 102));
        jLabel15.setText("Title");

        jLabel16.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(92, 98, 102));
        jLabel16.setText("Barcode");

        jLabel18.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(92, 98, 102));
        jLabel18.setText("Status");

        BookIDField.setBackground(new java.awt.Color(244, 245, 245));
        BookIDField.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        BookIDField.setForeground(new java.awt.Color(33, 38, 42));
        BookIDField.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        BookIDField.setText("-");
        BookIDField.setBorder(null);
        BookIDField.setFocusable(false);
        BookIDField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BookIDFieldActionPerformed(evt);
            }
        });

        TitleField.setBackground(new java.awt.Color(244, 245, 245));
        TitleField.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        TitleField.setForeground(new java.awt.Color(33, 38, 42));
        TitleField.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        TitleField.setText("-");
        TitleField.setBorder(null);
        TitleField.setFocusable(false);
        TitleField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TitleFieldActionPerformed(evt);
            }
        });

        AuthorField.setBackground(new java.awt.Color(244, 245, 245));
        AuthorField.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        AuthorField.setForeground(new java.awt.Color(33, 38, 42));
        AuthorField.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        AuthorField.setText("-");
        AuthorField.setBorder(null);
        AuthorField.setFocusable(false);
        AuthorField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AuthorFieldActionPerformed(evt);
            }
        });

        BarcodeField.setBackground(new java.awt.Color(244, 245, 245));
        BarcodeField.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        BarcodeField.setForeground(new java.awt.Color(33, 38, 42));
        BarcodeField.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        BarcodeField.setText("-");
        BarcodeField.setBorder(null);
        BarcodeField.setFocusable(false);
        BarcodeField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BarcodeFieldActionPerformed(evt);
            }
        });

        BookStatusField.setBackground(new java.awt.Color(244, 245, 245));
        BookStatusField.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        BookStatusField.setForeground(new java.awt.Color(33, 38, 42));
        BookStatusField.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        BookStatusField.setText("-");
        BookStatusField.setBorder(null);
        BookStatusField.setFocusable(false);
        BookStatusField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BookStatusFieldActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSeparator6, javax.swing.GroupLayout.PREFERRED_SIZE, 484, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jSeparator7, javax.swing.GroupLayout.PREFERRED_SIZE, 484, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jSeparator8, javax.swing.GroupLayout.PREFERRED_SIZE, 484, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jSeparator9, javax.swing.GroupLayout.PREFERRED_SIZE, 484, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jLabel18)))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(8, 8, 8)
                                .addComponent(jLabel13)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(BookIDField, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jLabel15)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(TitleField, javax.swing.GroupLayout.PREFERRED_SIZE, 334, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(15, 15, 15))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addComponent(jLabel14)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(AuthorField, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(17, 17, 17))
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addComponent(jLabel16)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(BarcodeField, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(15, 15, 15))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(BookStatusField, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(16, 16, 16))))))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(BookIDField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator6, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel15)
                    .addComponent(TitleField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator7, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(AuthorField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator8, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel16)
                    .addComponent(BarcodeField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator9, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BookStatusField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel18))
                .addContainerGap(32, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(BookSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 342, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(SearchBookBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addContainerGap(26, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BookSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SearchBookBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(33, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel3);

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));

        jLabel17.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel17.setText("Loan Details");

        jLabel19.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(92, 98, 102));
        jLabel19.setText("Issue Date");

        jLabel20.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(92, 98, 102));
        jLabel20.setText("Due Date (14 days)");

        DueDateField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DueDateFieldActionPerformed(evt);
            }
        });

        IssueDateField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                IssueDateFieldActionPerformed(evt);
            }
        });

        jPanel7.setLayout(new java.awt.GridLayout(1, 3, 30, 0));

        jLabel21.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(92, 98, 102));
        jLabel21.setText("Member :");

        FullnameField1.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        FullnameField1.setForeground(new java.awt.Color(33, 38, 42));
        FullnameField1.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        FullnameField1.setText("-");
        FullnameField1.setBorder(null);
        FullnameField1.setFocusable(false);
        FullnameField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FullnameField1ActionPerformed(evt);
            }
        });

        TitleField1.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        TitleField1.setForeground(new java.awt.Color(33, 38, 42));
        TitleField1.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        TitleField1.setText("-");
        TitleField1.setBorder(null);
        TitleField1.setFocusable(false);
        TitleField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TitleField1ActionPerformed(evt);
            }
        });

        jLabel22.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(92, 98, 102));
        jLabel22.setText("Book :");

        ConfirmIssueBtn.setBackground(new java.awt.Color(47, 52, 55));
        ConfirmIssueBtn.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        ConfirmIssueBtn.setForeground(new java.awt.Color(244, 245, 245));
        ConfirmIssueBtn.setText("Confirm Issue");
        ConfirmIssueBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ConfirmIssueBtnActionPerformed(evt);
            }
        });

        ClearBtn.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        ClearBtn.setForeground(new java.awt.Color(42, 111, 151));
        ClearBtn.setText("Clear");
        ClearBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ClearBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(IssueDateField))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(DueDateField, javax.swing.GroupLayout.PREFERRED_SIZE, 274, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(120, 120, 120)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addComponent(ClearBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(ConfirmIssueBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel22)
                                    .addComponent(jLabel21))
                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel6Layout.createSequentialGroup()
                                        .addGap(36, 36, 36)
                                        .addComponent(FullnameField1, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel6Layout.createSequentialGroup()
                                        .addGap(9, 9, 9)
                                        .addComponent(TitleField1, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(16, 16, 16))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                        .addComponent(jLabel17)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel17)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel19)
                    .addComponent(jLabel20))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(DueDateField, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(IssueDateField, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(27, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel21)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel22)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(FullnameField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(TitleField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ConfirmIssueBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ClearBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(49, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addGap(37, 37, 37)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 358, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(33, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void SearchMemberBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchMemberBtnActionPerformed
        String search = MemberSearchField.getText().trim();
        
        if (search.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a member ID, phone or fullname.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/library_management_system", "root", "06dracilla28?")) {

            String sql = "SELECT m.member_id, m.full_name, m.phone, s.status_name AS status, "
                       + "COUNT(CASE WHEN l.status IN ('active','overdue') THEN 1 END) AS active_loans, "
                       + "COALESCE(SUM(CASE WHEN f.status = 'unpaid' THEN f.amount END), 0) AS unpaid_fines "
                       + "FROM members m "
                       + "JOIN status s ON m.status_id = s.status_id "
                       + "LEFT JOIN loans l ON m.member_id = l.member_id "
                       + "LEFT JOIN fines f ON m.member_id = f.member_id "
                       + "WHERE m.member_id = ? OR m.full_name LIKE ? OR m.phone LIKE ? "
                       + "GROUP BY m.member_id, m.full_name, m.phone, s.status_name";

            PreparedStatement ps = con.prepareStatement(sql);
            
            try {
                int id = Integer.parseInt(search);
                ps.setInt(1, id);
            } catch (NumberFormatException e) {
                ps.setInt(1, -1);
            }
            ps.setString(2, "%" + search + "%");
            ps.setString(3, search);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                MemberIDField.setText(String.valueOf(rs.getInt("member_id")));
                FullnameField.setText(rs.getString("full_name"));
                PhoneField.setText(rs.getString("phone"));
                StatusField.setText(rs.getString("status"));
                ActiveLoansField.setText(String.valueOf(rs.getInt("active_loans")));
                FinesField.setText("Rs. " + String.format("%.2f", rs.getDouble("unpaid_fines")));
                
                FullnameField1.setText(rs.getString("full_name"));
            } else {
                JOptionPane.showMessageDialog(this, "Member not found.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_SearchMemberBtnActionPerformed

    private void MemberSearchFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MemberSearchFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_MemberSearchFieldActionPerformed

    private void MemberIDFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MemberIDFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_MemberIDFieldActionPerformed

    private void FullnameFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FullnameFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_FullnameFieldActionPerformed

    private void PhoneFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PhoneFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PhoneFieldActionPerformed

    private void ActiveLoansFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ActiveLoansFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ActiveLoansFieldActionPerformed

    private void FinesFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FinesFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_FinesFieldActionPerformed

    private void StatusFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_StatusFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_StatusFieldActionPerformed

    private void BookSearchFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BookSearchFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BookSearchFieldActionPerformed

    private void SearchBookBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchBookBtnActionPerformed
        String bookSearch = BookSearchField.getText().trim();
        
        if (bookSearch.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a Barcode,ISBN or Title.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/library_management_system", "root", "06dracilla28?")) {

            String sql = "SELECT b.book_id, b.title, b.barcode, b.isbn, a.name AS author, b.status FROM books b "
                    + "JOIN authors a ON b.author_id = a.author_id WHERE b.barcode LIKE ? OR b.title LIKE ? OR b.isbn LIKE ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, bookSearch);
            ps.setString(2, "%" + bookSearch + "%");
            ps.setString(3, bookSearch);

            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                BookIDField.setText(String.valueOf(rs.getInt("book_id")));
                TitleField.setText(rs.getString("title"));
                AuthorField.setText(rs.getString("author"));
                BarcodeField.setText(rs.getString("barcode"));
                BookStatusField.setText(rs.getString("status"));
                
                TitleField1.setText(rs.getString("title"));

                if (!rs.getString("status").equals("available")) {
                    JOptionPane.showMessageDialog(this, "This book is not available for issue.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Book not found.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_SearchBookBtnActionPerformed

    private void BookIDFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BookIDFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BookIDFieldActionPerformed

    private void TitleFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TitleFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TitleFieldActionPerformed

    private void AuthorFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AuthorFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_AuthorFieldActionPerformed

    private void BarcodeFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BarcodeFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BarcodeFieldActionPerformed

    private void BookStatusFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BookStatusFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BookStatusFieldActionPerformed

    private void DueDateFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DueDateFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_DueDateFieldActionPerformed

    private void IssueDateFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IssueDateFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_IssueDateFieldActionPerformed

    private void FullnameField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FullnameField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_FullnameField1ActionPerformed

    private void TitleField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TitleField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TitleField1ActionPerformed

    private void ConfirmIssueBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ConfirmIssueBtnActionPerformed
        
        if (MemberIDField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select the member!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (BookIDField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select the book!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            int memberID = Integer.parseInt(MemberIDField.getText());
            int bookID = Integer.parseInt(BookIDField.getText());
            java.sql.Date issueDate = java.sql.Date.valueOf(IssueDateField.getText().trim());
            java.sql.Date dueDate = java.sql.Date.valueOf(DueDateField.getText().trim());
            
            String status = "active";
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/library_management_system", "root", "06dracilla28?");

            String sql = "INSERT INTO loans (book_id, member_id, issued_date, due_date, status) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, bookID);
            ps.setInt(2, memberID);
            ps.setDate(3, issueDate);
            ps.setDate(4, dueDate);
            ps.setString(5, status);

            int rows = ps.executeUpdate();
            PreparedStatement ps2 = con.prepareStatement(
                "UPDATE books SET status = 'issued' WHERE book_id = ?");
            ps2.setInt(1, bookID);
            ps2.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Book loaned successfully! ✨");
                clearForm();
                logger.info("Book ID " + bookID + " issued to Member ID " + memberID);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to loan book", "Error", JOptionPane.ERROR_MESSAGE);
            }
            con.close();
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error occurred", "Error", JOptionPane.ERROR_MESSAGE);
            logger.error("Issue book error: " + e.getMessage());
        }
    }//GEN-LAST:event_ConfirmIssueBtnActionPerformed

    private void ClearBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ClearBtnActionPerformed
        clearForm();
    }//GEN-LAST:event_ClearBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField ActiveLoansField;
    private javax.swing.JTextField AuthorField;
    private javax.swing.JTextField BarcodeField;
    private javax.swing.JTextField BookIDField;
    private javax.swing.JTextField BookSearchField;
    private javax.swing.JTextField BookStatusField;
    private javax.swing.JButton ClearBtn;
    private javax.swing.JButton ConfirmIssueBtn;
    private javax.swing.JTextField DueDateField;
    private javax.swing.JTextField FinesField;
    private javax.swing.JTextField FullnameField;
    private javax.swing.JTextField FullnameField1;
    private javax.swing.JTextField IssueDateField;
    private javax.swing.JTextField MemberIDField;
    private javax.swing.JTextField MemberSearchField;
    private javax.swing.JTextField PhoneField;
    private javax.swing.JButton SearchBookBtn;
    private javax.swing.JButton SearchMemberBtn;
    private javax.swing.JTextField StatusField;
    private javax.swing.JTextField TitleField;
    private javax.swing.JTextField TitleField1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JSeparator jSeparator7;
    private javax.swing.JSeparator jSeparator8;
    private javax.swing.JSeparator jSeparator9;
    // End of variables declaration//GEN-END:variables
}
