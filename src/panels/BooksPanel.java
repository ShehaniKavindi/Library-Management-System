
package panels;

import gui.AddBook;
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


public class BooksPanel extends javax.swing.JPanel {


        
    public BooksPanel() {
        initComponents();
        setColumnSizes();
        loadCategoryCombo();
        loadBooks();
    }
    
    private void setColumnSizes() {
        TableColumnModel columnModel = BookTable.getColumnModel();

        columnModel.getColumn(0).setPreferredWidth(50);
        columnModel.getColumn(1).setPreferredWidth(220);
        columnModel.getColumn(2).setPreferredWidth(150);
        columnModel.getColumn(3).setPreferredWidth(130);
        columnModel.getColumn(4).setPreferredWidth(150);
        columnModel.getColumn(5).setPreferredWidth(100);
    }
    
    private void loadCategoryCombo() {
        try (Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/library_management_system", "root", "06dracilla28?")) {

            CategoryCombo.addItem("All Categories");

            ResultSet rs = con.createStatement()
                .executeQuery("SELECT name FROM categories ORDER BY name ASC");
            while (rs.next()) {
                CategoryCombo.addItem(rs.getString("name"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void searchBooks(String keyword) {
        try (Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/library_management_system", "root", "06dracilla28?")) {

            String sql = "SELECT b.book_id, b.title, b.isbn, b.barcode, "
                       + "a.name AS author, c.name AS category, p.name AS publisher, "
                       + "b.shelf_location, b.status, b.added_date "
                       + "FROM books b "
                       + "JOIN authors a ON b.author_id = a.author_id "
                       + "JOIN categories c ON b.category_id = c.category_id "
                       + "JOIN publishers p ON b.publisher_id = p.publisher_id "
                       + "WHERE b.title LIKE ? OR b.isbn LIKE ? "
                       + "OR b.barcode LIKE ? OR a.name LIKE ? "
                       + "ORDER BY b.book_id ASC";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ps.setString(3, "%" + keyword + "%");
            ps.setString(4, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();

            DefaultTableModel model = (DefaultTableModel) BookTable.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("book_id"),
                    rs.getString("title"),
                    rs.getString("isbn"),
                    rs.getString("barcode"),
                    rs.getString("author"),
                    rs.getString("category"),
                    rs.getString("publisher"),
                    rs.getString("shelf_location"),
                    rs.getString("status"),
                    rs.getString("added_date")
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadBooks(){
        try(Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/library_management_system", "root", "06dracilla28?")){
            String sql = "SELECT b.book_id,b.title,b.isbn,b.barcode,a.name AS author,c.name AS category, p.name AS publisher,"
                    + "b.shelf_location, b.status, b.added_date FROM books b JOIN authors a "
                    + "ON b.author_id = a.author_id JOIN categories c ON b.category_id  = c.category_id JOIN publishers p "
                    + "ON b.publisher_id = p.publisher_id ORDER BY b.book_id ASC;";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            DefaultTableModel model = (DefaultTableModel) BookTable.getModel();
            model.setRowCount(0);
            
            while(rs.next()){
                Vector<String> data = new Vector<>();
                data.add(rs.getString("book_id"));
                data.add(rs.getString("title"));
                data.add(rs.getString("author"));
                data.add(rs.getString("category"));
                data.add(rs.getString("publisher"));
                data.add(rs.getString("isbn"));
                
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
        ExportBooksBtn = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        CategoryCombo = new javax.swing.JComboBox<>();
        SearchField = new javax.swing.JTextField();
        SearchBtn = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        BookTable = new javax.swing.JTable();
        AddBookBtn = new javax.swing.JButton();

        setBackground(new java.awt.Color(244, 245, 245));
        setPreferredSize(new java.awt.Dimension(1180, 480));

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel1.setText("Books");

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(92, 98, 102));
        jLabel2.setText("Manage books records");

        ExportBooksBtn.setBackground(new java.awt.Color(47, 52, 55));
        ExportBooksBtn.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        ExportBooksBtn.setForeground(new java.awt.Color(244, 245, 245));
        ExportBooksBtn.setText("Export");
        ExportBooksBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ExportBooksBtnActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        CategoryCombo.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
        CategoryCombo.setForeground(new java.awt.Color(33, 38, 42));
        CategoryCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All categories" }));
        CategoryCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CategoryComboActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(CategoryCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 359, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(CategoryCombo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        SearchField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SearchFieldActionPerformed(evt);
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

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(SearchField, javax.swing.GroupLayout.DEFAULT_SIZE, 607, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(SearchBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(SearchBtn, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(SearchField, javax.swing.GroupLayout.Alignment.LEADING))
                .addContainerGap())
        );

        BookTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Title", "Author", "Category", "Publisher", "ISBN"
            }
        ));
        BookTable.setRowHeight(30);
        BookTable.setShowHorizontalLines(true);
        BookTable.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(BookTable);
        if (BookTable.getColumnModel().getColumnCount() > 0) {
            BookTable.getColumnModel().getColumn(0).setResizable(false);
            BookTable.getColumnModel().getColumn(1).setResizable(false);
            BookTable.getColumnModel().getColumn(2).setResizable(false);
            BookTable.getColumnModel().getColumn(3).setResizable(false);
            BookTable.getColumnModel().getColumn(4).setResizable(false);
            BookTable.getColumnModel().getColumn(5).setResizable(false);
        }

        AddBookBtn.setBackground(new java.awt.Color(47, 52, 55));
        AddBookBtn.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        AddBookBtn.setForeground(new java.awt.Color(244, 245, 245));
        AddBookBtn.setText("Add Book");
        AddBookBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddBookBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(AddBookBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(778, 778, 778)
                    .addComponent(ExportBooksBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(271, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2))
                    .addComponent(AddBookBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(17, 17, 17)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 339, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(15, 15, 15)
                    .addComponent(ExportBooksBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(429, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void SearchFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SearchFieldActionPerformed

    private void AddBookBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddBookBtnActionPerformed
        AddBookBtn.addActionListener(e -> {
            AddBook addBook = new AddBook();
            addBook.setVisible(true);
        });
    }//GEN-LAST:event_AddBookBtnActionPerformed

    private void ExportBooksBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ExportBooksBtnActionPerformed
        try {

            InputStream report = getClass().getClassLoader().getResourceAsStream("reports/books.jasper");

            if (report == null) {
                JOptionPane.showMessageDialog(this, "books.jasper NOT FOUND");
                return;
            }

            JRTableModelDataSource ds = new JRTableModelDataSource(BookTable.getModel());

            Map<String, Object> params = new HashMap<>();

            JasperPrint print = JasperFillManager.fillReport(report, params, ds);

            JasperViewer.viewReport(print, false);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_ExportBooksBtnActionPerformed

    private void SearchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchBtnActionPerformed
        String keyword = SearchField.getText().trim();
        if (keyword.isEmpty() || keyword.equals("search ...")) {
            loadBooks();
            return;
        }
        searchBooks(keyword);
    }//GEN-LAST:event_SearchBtnActionPerformed

    private void CategoryComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CategoryComboActionPerformed
        
        String category = CategoryCombo.getSelectedItem().toString();
        String keyword = SearchField.getText().trim();

        try (Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/library_management_system", "root", "06dracilla28?")) {

            String sql = "SELECT b.book_id, b.title, b.isbn, b.barcode, "
                       + "a.name AS author, c.name AS category, p.name AS publisher, "
                       + "b.shelf_location, b.status, b.added_date "
                       + "FROM books b "
                       + "JOIN authors a ON b.author_id = a.author_id "
                       + "JOIN categories c ON b.category_id = c.category_id "
                       + "JOIN publishers p ON b.publisher_id = p.publisher_id "
                       + "WHERE (b.title LIKE ? OR b.isbn LIKE ? OR a.name LIKE ?) ";

            if (!category.equals("All Categories")) {
                sql += "AND c.name = ? ";
            }
            sql += "ORDER BY b.book_id ASC";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ps.setString(3, "%" + keyword + "%");

            if (!category.equals("All Categories")) {
                ps.setString(4, category);
            }

            ResultSet rs = ps.executeQuery();

            DefaultTableModel model = (DefaultTableModel) BookTable.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("book_id"),
                    rs.getString("title"),
                    rs.getString("isbn"),
                    rs.getString("barcode"),
                    rs.getString("author"),
                    rs.getString("category"),
                    rs.getString("publisher"),
                    rs.getString("shelf_location"),
                    rs.getString("status"),
                    rs.getString("added_date")
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_CategoryComboActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddBookBtn;
    private javax.swing.JTable BookTable;
    private javax.swing.JComboBox<String> CategoryCombo;
    private javax.swing.JButton ExportBooksBtn;
    private javax.swing.JButton SearchBtn;
    private javax.swing.JTextField SearchField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
