
package panels;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import javax.swing.JOptionPane;


public class ReturnBookPanel extends javax.swing.JPanel {

    private static final org.apache.logging.log4j.Logger logger = 
    org.apache.logging.log4j.LogManager.getLogger(ReturnBookPanel.class);

    public ReturnBookPanel() {
        initComponents();
        setReturnDate();
    }
    
    private void setReturnDate(){
        java.sql.Date returnDate = new java.sql.Date(System.currentTimeMillis());
        ReturnDateField.setText(returnDate.toString());
    }

    private void clearForm() {
        BookSearchField.setText("");
        BookIDField.setText("");
        TitleField.setText("");
        AuthorField.setText("");
        BarcodeField.setText("");
        BookStatusField.setText("");

        LoanIDField.setText("");
        MemberNameField.setText("");
        PhoneField.setText("");
        IssuedDateField.setText("");
        DueDateField.setText("");
        DaysOverdueField.setText("");
        LoanStatusField.setText("");
        
        DaysOverdueField1.setText("");
        OverDueFineField.setText("");
        FineStatusField.setText("");
                
        BookSearchField.requestFocus();
    }
    
    private void setLoan(){
        try (Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/library_management_system", "root", "06dracilla28?")) {

        String sql = "SELECT l.loan_id, l.issued_date, l.due_date, l.status AS loan_status, m.full_name, m.phone, b.book_id, "
                + "b.title, b.barcode, b.status AS book_status, a.name AS author FROM loans l "
                + "JOIN members m ON l.member_id = m.member_id JOIN books b ON l.book_id = b.book_id "
                + "JOIN authors a ON b.author_id = a.author_id WHERE l.book_id = ? AND l.status IN ('active', 'overdue');";

        PreparedStatement ps = con.prepareStatement(sql);

        int bookId = Integer.parseInt(BookIDField.getText());
        ps.setInt(1, bookId);
        
        

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            LoanIDField.setText(rs.getString("loan_id"));
            MemberNameField.setText(rs.getString("full_name"));
            PhoneField.setText(rs.getString("phone"));
            IssuedDateField.setText(rs.getString("issued_date"));
            DueDateField.setText(rs.getString("due_date"));
            LoanStatusField.setText(rs.getString("loan_status"));
            
            calculateFine();

        } else {
            JOptionPane.showMessageDialog(this, "Loan not found.", "Error", JOptionPane.ERROR_MESSAGE);
        }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void calculateFine() {
        try {
            java.sql.Date dueDate = java.sql.Date.valueOf(DueDateField.getText());
            LocalDate due = dueDate.toLocalDate();
            LocalDate today = LocalDate.now();

            long daysOverdue = java.time.temporal.ChronoUnit.DAYS.between(due, today);

            if (daysOverdue > 0) {
                double fine = daysOverdue * 10.0;

                DaysOverdueField.setText(daysOverdue + " days");
                DaysOverdueField1.setText(String.valueOf(daysOverdue));
                OverDueFineField.setText(String.format("Rs. %.2f", fine));
                FineStatusField.setText("Unpaid");
            } else {
                DaysOverdueField.setText("0");
                DaysOverdueField1.setText("0");
                OverDueFineField.setText("Rs. 0.00");
                FineStatusField.setText("No fine");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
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
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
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
        LoanIDField = new javax.swing.JTextField();
        MemberNameField = new javax.swing.JTextField();
        PhoneField = new javax.swing.JTextField();
        IssuedDateField = new javax.swing.JTextField();
        DueDateField = new javax.swing.JTextField();
        DaysOverdueField = new javax.swing.JTextField();
        jSeparator10 = new javax.swing.JSeparator();
        jLabel23 = new javax.swing.JLabel();
        LoanStatusField = new javax.swing.JTextField();
        jPanel6 = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        ReturnDateField = new javax.swing.JTextField();
        FineStatusField = new javax.swing.JTextField();
        ConfirmReturnBtn = new javax.swing.JButton();
        ClearBtn = new javax.swing.JButton();
        jPanel8 = new javax.swing.JPanel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        DaysOverdueField1 = new javax.swing.JTextField();
        OverDueFineField = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel1.setText("Return Book");

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(92, 98, 102));
        jLabel2.setText("Process a book return and calculate any overdue fines");

        jPanel1.setBackground(new java.awt.Color(244, 245, 245));
        jPanel1.setLayout(new java.awt.GridLayout(1, 0, 30, 10));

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
                .addContainerGap(36, Short.MAX_VALUE))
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

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel3.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel3.setText("Loan Details");

        jPanel4.setBackground(new java.awt.Color(244, 245, 245));
        jPanel4.setForeground(new java.awt.Color(244, 245, 245));

        jLabel7.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(92, 98, 102));
        jLabel7.setText("Loan ID");

        jLabel8.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(92, 98, 102));
        jLabel8.setText("Phone");

        jLabel9.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(92, 98, 102));
        jLabel9.setText("Member");

        jLabel11.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(92, 98, 102));
        jLabel11.setText("Issued Date");

        jLabel10.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(92, 98, 102));
        jLabel10.setText("Due Date");

        jLabel12.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(92, 98, 102));
        jLabel12.setText("Days Overdue");

        LoanIDField.setBackground(new java.awt.Color(244, 245, 245));
        LoanIDField.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        LoanIDField.setForeground(new java.awt.Color(33, 38, 42));
        LoanIDField.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        LoanIDField.setText("-");
        LoanIDField.setBorder(null);
        LoanIDField.setFocusable(false);
        LoanIDField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LoanIDFieldActionPerformed(evt);
            }
        });

        MemberNameField.setBackground(new java.awt.Color(244, 245, 245));
        MemberNameField.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        MemberNameField.setForeground(new java.awt.Color(33, 38, 42));
        MemberNameField.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        MemberNameField.setText("-");
        MemberNameField.setBorder(null);
        MemberNameField.setFocusable(false);
        MemberNameField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MemberNameFieldActionPerformed(evt);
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

        IssuedDateField.setBackground(new java.awt.Color(244, 245, 245));
        IssuedDateField.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        IssuedDateField.setForeground(new java.awt.Color(33, 38, 42));
        IssuedDateField.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        IssuedDateField.setText("-");
        IssuedDateField.setBorder(null);
        IssuedDateField.setFocusable(false);
        IssuedDateField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                IssuedDateFieldActionPerformed(evt);
            }
        });

        DueDateField.setBackground(new java.awt.Color(244, 245, 245));
        DueDateField.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        DueDateField.setForeground(new java.awt.Color(33, 38, 42));
        DueDateField.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        DueDateField.setText("-");
        DueDateField.setBorder(null);
        DueDateField.setFocusable(false);
        DueDateField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DueDateFieldActionPerformed(evt);
            }
        });

        DaysOverdueField.setBackground(new java.awt.Color(244, 245, 245));
        DaysOverdueField.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        DaysOverdueField.setForeground(new java.awt.Color(33, 38, 42));
        DaysOverdueField.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        DaysOverdueField.setText("-");
        DaysOverdueField.setBorder(null);
        DaysOverdueField.setFocusable(false);
        DaysOverdueField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DaysOverdueFieldActionPerformed(evt);
            }
        });

        jLabel23.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(92, 98, 102));
        jLabel23.setText("Loan Status");

        LoanStatusField.setBackground(new java.awt.Color(244, 245, 245));
        LoanStatusField.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        LoanStatusField.setForeground(new java.awt.Color(33, 38, 42));
        LoanStatusField.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        LoanStatusField.setText("-");
        LoanStatusField.setBorder(null);
        LoanStatusField.setFocusable(false);
        LoanStatusField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LoanStatusFieldActionPerformed(evt);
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
                        .addContainerGap(16, Short.MAX_VALUE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(8, 8, 8)
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(LoanIDField, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(MemberNameField, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                                .addComponent(IssuedDateField, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(15, 15, 15))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel10)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(DueDateField, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(16, 16, 16))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel12)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(DaysOverdueField, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(16, 16, 16))))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jLabel23)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(LoanStatusField, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jSeparator10, javax.swing.GroupLayout.PREFERRED_SIZE, 484, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(LoanIDField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(MemberNameField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                    .addComponent(IssuedDateField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(DueDateField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(4, 4, 4)
                .addComponent(jSeparator5, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(DaysOverdueField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator10, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel23)
                    .addComponent(LoanStatusField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(13, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(26, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel3)
                .addGap(18, 18, 18)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(42, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2);

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));

        jLabel17.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel17.setText("Fine Calculation");

        jPanel7.setLayout(new java.awt.GridLayout(1, 3, 30, 0));

        ReturnDateField.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        ReturnDateField.setForeground(new java.awt.Color(33, 38, 42));
        ReturnDateField.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        ReturnDateField.setText("-");
        ReturnDateField.setBorder(null);
        ReturnDateField.setFocusable(false);
        ReturnDateField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ReturnDateFieldActionPerformed(evt);
            }
        });

        FineStatusField.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        FineStatusField.setForeground(new java.awt.Color(33, 38, 42));
        FineStatusField.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        FineStatusField.setText("-");
        FineStatusField.setBorder(null);
        FineStatusField.setFocusable(false);
        FineStatusField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FineStatusFieldActionPerformed(evt);
            }
        });

        ConfirmReturnBtn.setBackground(new java.awt.Color(47, 52, 55));
        ConfirmReturnBtn.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        ConfirmReturnBtn.setForeground(new java.awt.Color(244, 245, 245));
        ConfirmReturnBtn.setText("Confirm Return");
        ConfirmReturnBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ConfirmReturnBtnActionPerformed(evt);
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

        jPanel8.setBackground(new java.awt.Color(252, 240, 240));
        jPanel8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(179, 38, 30)));

        jLabel21.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(179, 38, 30));
        jLabel21.setText("Overdue Fine");

        jLabel22.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(179, 38, 30));
        jLabel22.setText(" days × Rs. 10.00 per day");

        DaysOverdueField1.setBackground(new java.awt.Color(252, 240, 240));
        DaysOverdueField1.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        DaysOverdueField1.setForeground(new java.awt.Color(179, 38, 30));
        DaysOverdueField1.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        DaysOverdueField1.setText("0");
        DaysOverdueField1.setBorder(null);
        DaysOverdueField1.setFocusable(false);
        DaysOverdueField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DaysOverdueField1ActionPerformed(evt);
            }
        });

        OverDueFineField.setBackground(new java.awt.Color(252, 240, 240));
        OverDueFineField.setFont(new java.awt.Font("Verdana", 1, 13)); // NOI18N
        OverDueFineField.setForeground(new java.awt.Color(179, 38, 30));
        OverDueFineField.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        OverDueFineField.setText("RS. 0.00");
        OverDueFineField.setBorder(null);
        OverDueFineField.setFocusable(false);
        OverDueFineField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OverDueFineFieldActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel21)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(DaysOverdueField1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(3, 3, 3)
                        .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 67, Short.MAX_VALUE)
                .addComponent(OverDueFineField, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(OverDueFineField, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addComponent(jLabel21)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel22)
                            .addComponent(DaysOverdueField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel19.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(92, 98, 102));
        jLabel19.setText("Return Date :");

        jLabel20.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(92, 98, 102));
        jLabel20.setText("Fine Status");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel17)
                    .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(ClearBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(ConfirmReturnBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 217, Short.MAX_VALUE)
                        .addGap(48, 48, 48))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel19, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel20, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(12, 12, 12)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(FineStatusField, javax.swing.GroupLayout.DEFAULT_SIZE, 209, Short.MAX_VALUE)
                            .addComponent(ReturnDateField))
                        .addGap(56, 56, 56))))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(jLabel17)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(21, 21, 21))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                        .addGap(0, 10, Short.MAX_VALUE)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(ReturnDateField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel19))
                        .addGap(12, 12, 12)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(FineStatusField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel20))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(19, 19, 19))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(ConfirmReturnBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(ClearBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap())))))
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
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 321, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(20, Short.MAX_VALUE))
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
                .addContainerGap(23, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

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


            if (rs.getString("status").equals("issued")) {
                setLoan();
            } else {
                LoanIDField.setText("");
                MemberNameField.setText("");
                PhoneField.setText("");
                IssuedDateField.setText("");
                DueDateField.setText("");
                DaysOverdueField.setText("");
                LoanStatusField.setText("");

                JOptionPane.showMessageDialog(this,
                        "This book is currently available and has no active loan.",
                        "Information",
                        JOptionPane.INFORMATION_MESSAGE);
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

    private void ReturnDateFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ReturnDateFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ReturnDateFieldActionPerformed

    private void FineStatusFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FineStatusFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_FineStatusFieldActionPerformed

    private void ConfirmReturnBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ConfirmReturnBtnActionPerformed
        if (LoanIDField.getText().isEmpty() || LoanIDField.getText().equals("-")) {
            JOptionPane.showMessageDialog(this, "No active loan found to return.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "Confirm return for: " + TitleField.getText() + "?",
            "Confirm Return", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        try (Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/library_management_system", "root", "06dracilla28?")) {

            int loanId  = Integer.parseInt(LoanIDField.getText());
            int bookId  = Integer.parseInt(BookIDField.getText());
            double fine = Double.parseDouble(
                OverDueFineField.getText().replace("Rs. ", "").trim());

            PreparedStatement ps1 = con.prepareStatement(
                "UPDATE loans SET returned_date = CURDATE(), status = 'returned' WHERE loan_id = ?");
            ps1.setInt(1, loanId);
            ps1.executeUpdate();

            PreparedStatement ps2 = con.prepareStatement(
                "UPDATE books SET status = 'available' WHERE book_id = ?");
            ps2.setInt(1, bookId);
            ps2.executeUpdate();

            if (fine > 0) {
                PreparedStatement psM = con.prepareStatement(
                    "SELECT member_id FROM loans WHERE loan_id = ?");
                psM.setInt(1, loanId);
                ResultSet rsM = psM.executeQuery();
                if (rsM.next()) {
                    int memberId = rsM.getInt("member_id");
                    PreparedStatement ps3 = con.prepareStatement(
                        "INSERT INTO fines (loan_id, member_id, amount, reason, status, created_date) "
                      + "VALUES (?, ?, ?, 'Overdue return', 'unpaid', CURDATE())");
                    ps3.setInt(1, loanId);
                    ps3.setInt(2, memberId);
                    ps3.setDouble(3, fine);
                    ps3.executeUpdate();
                    logger.info("Fine of Rs." + fine + " created for loan ID " + loanId);
                }
            }

            JOptionPane.showMessageDialog(this, "Book returned successfully! ✅");
            clearForm();
            logger.info("Book ID " + bookId + " returned by Member: " + MemberNameField.getText());

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            logger.error("Return book error: " + e.getMessage());
        }
        
    }//GEN-LAST:event_ConfirmReturnBtnActionPerformed

    private void ClearBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ClearBtnActionPerformed
        clearForm();
    }//GEN-LAST:event_ClearBtnActionPerformed

    private void DaysOverdueFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DaysOverdueFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_DaysOverdueFieldActionPerformed

    private void DueDateFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DueDateFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_DueDateFieldActionPerformed

    private void IssuedDateFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IssuedDateFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_IssuedDateFieldActionPerformed

    private void PhoneFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PhoneFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PhoneFieldActionPerformed

    private void MemberNameFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MemberNameFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_MemberNameFieldActionPerformed

    private void LoanIDFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LoanIDFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LoanIDFieldActionPerformed

    private void LoanStatusFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LoanStatusFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LoanStatusFieldActionPerformed

    private void DaysOverdueField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DaysOverdueField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_DaysOverdueField1ActionPerformed

    private void OverDueFineFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OverDueFineFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_OverDueFineFieldActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField AuthorField;
    private javax.swing.JTextField BarcodeField;
    private javax.swing.JTextField BookIDField;
    private javax.swing.JTextField BookSearchField;
    private javax.swing.JTextField BookStatusField;
    private javax.swing.JButton ClearBtn;
    private javax.swing.JButton ConfirmReturnBtn;
    private javax.swing.JTextField DaysOverdueField;
    private javax.swing.JTextField DaysOverdueField1;
    private javax.swing.JTextField DueDateField;
    private javax.swing.JTextField FineStatusField;
    private javax.swing.JTextField IssuedDateField;
    private javax.swing.JTextField LoanIDField;
    private javax.swing.JTextField LoanStatusField;
    private javax.swing.JTextField MemberNameField;
    private javax.swing.JTextField OverDueFineField;
    private javax.swing.JTextField PhoneField;
    private javax.swing.JTextField ReturnDateField;
    private javax.swing.JButton SearchBookBtn;
    private javax.swing.JTextField TitleField;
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
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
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
    private javax.swing.JPanel jPanel8;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator10;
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
