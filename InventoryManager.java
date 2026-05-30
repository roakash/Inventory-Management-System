import java.sql.*;

public class InventoryManager {

    // CREATE
    public void addProduct(String name, String category, double price, int quantity) {
        String sql = "INSERT INTO products (name, category, price, quantity) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, category);
            pstmt.setDouble(3, price);
            pstmt.setInt(4, quantity);
            pstmt.executeUpdate();
            System.out.println("--- Product added successfully! ---");
        } catch (Exception e) {
            System.out.println("Error adding product: " + e.getMessage());
        }
    }

    // READ
    public void viewProducts() {
        String sql = "SELECT * FROM products";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("\nID | Name | Category | Price | Qty");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " + rs.getString("name") + 
                                   " | " + rs.getString("category") + 
                                   " | " + rs.getDouble("price") + 
                                   " | " + rs.getInt("quantity"));
            }
        } catch (Exception e) {
            System.out.println("Error viewing products: " + e.getMessage());
        }
    }

    // UPDATE
    public void updateStock(int id, int newQuantity) {
        String sql = "UPDATE products SET quantity = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, newQuantity);
            pstmt.setInt(2, id);
            int rows = pstmt.executeUpdate();
            if (rows > 0) System.out.println("--- Stock updated successfully! ---");
            else System.out.println("Product ID not found.");
        } catch (Exception e) {
            System.out.println("Error updating stock: " + e.getMessage());
        }
    }

    // DELETE
    public void deleteProduct(int id) {
        String sql = "DELETE FROM products WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            if (rows > 0) System.out.println("--- Product deleted successfully! ---");
            else System.out.println("Product ID not found.");
        } catch (Exception e) {
            System.out.println("Error deleting product: " + e.getMessage());
        }
    }
}