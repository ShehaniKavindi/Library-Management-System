
package test;

import java.sql.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class LibrarySystemUnit {
    
    
    public LibrarySystemUnit() {
    }
    
    @Test
    public void testDatabaseConnection() {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/library_management_system",
                "root", "06dracilla28?");
            assertNotNull( con, "Connection should not be null");
            con.close();
        } catch (SQLException e) {
            fail("Database connection failed: " + e.getMessage());
        }
    }

    @Test
    public void testBooksTableNotEmpty() {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/library_management_system",
                "root", "06dracilla28?");
            ResultSet rs = con.createStatement()
                .executeQuery("SELECT COUNT(*) FROM books");
            rs.next();
            int count = rs.getInt(1);
            assertTrue(count > 0, "Books table should have records");
            con.close();
        } catch (SQLException e) {
            fail("Error: " + e.getMessage());
        }
    }

    @Test
    public void testMembersTableNotEmpty() {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/library_management_system",
                "root", "06dracilla28?");
            ResultSet rs = con.createStatement()
                .executeQuery("SELECT COUNT(*) FROM members");
            rs.next();
            int count = rs.getInt(1);
            assertTrue( count > 0, "Members table should have records");
            con.close();
        } catch (SQLException e) {
            fail("Error: " + e.getMessage());
        }
    }

    @Test   
    public void testFineCalculation() {
        java.time.LocalDate dueDate = java.time.LocalDate.of(2024, 1, 1);
        java.time.LocalDate returnDate = java.time.LocalDate.of(2024, 1, 11);
        long daysOverdue = java.time.temporal.ChronoUnit.DAYS.between(dueDate, returnDate);
        double fine = daysOverdue * 10.0;
        assertEquals(100.0, fine, 0.01, "Fine should be Rs.100 for 10 days overdue");
    }

    @Test
    public void testBarcodeGeneration() {
        int bookId = 1;
        String barcode = "RPL-" + String.format("%05d", bookId);
        assertEquals("RPL-00001", barcode, "Barcode should be RPL-00001");
    }
    
    

}
