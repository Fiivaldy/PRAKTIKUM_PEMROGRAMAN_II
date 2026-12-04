package org.example.module07.dao.impl;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.example.module07.config.DatabaseConnection;
import org.example.module07.dao.SaleDAO;
import org.example.module07.model.Sale;

import java.sql.*;

public class SaleDAOImpl implements SaleDAO {

    @Override
    public void addSale(Sale sale) {
        String query = "INSERT INTO sales (book_id, customer_id, quantity, total_price, sale_date) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            fillStatement(pstmt, sale);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public ObservableList<Sale> findAllSales() {
        ObservableList<Sale> list = FXCollections.observableArrayList();
        String query = "SELECT s.sale_id, s.book_id, s.customer_id, s.quantity, s.total_price, s.sale_date, "
                + "b.title, c.email "
                + "FROM sales s "
                + "JOIN books b ON s.book_id = b.book_id "
                + "JOIN customers c ON s.customer_id = c.customer_id "
                + "ORDER BY s.sale_id";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                int quantity = rs.getInt("quantity");
                double price = quantity == 0 ? 0 : rs.getDouble("total_price") / quantity;

                list.add(new Sale(
                        rs.getInt("sale_id"),
                        rs.getInt("book_id"),
                        rs.getInt("customer_id"),
                        quantity,
                        price,
                        rs.getDate("sale_date").toLocalDate(),
                        rs.getString("title"),
                        rs.getString("email")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public void updateSale(Sale sale) {
        String query = "UPDATE sales SET book_id = ?, customer_id = ?, quantity = ?, " + "total_price = ?, sale_date = ? WHERE sale_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            fillStatement(pstmt, sale);
            pstmt.setInt(6, sale.getSaleId());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteSale(int saleId) {
        String query = "DELETE FROM sales WHERE sale_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, saleId);

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void fillStatement(PreparedStatement pstmt, Sale sale) throws SQLException {
        pstmt.setInt(1, sale.getBookId());
        pstmt.setInt(2, sale.getCustomerId());
        pstmt.setInt(3, sale.getQuantity());
        pstmt.setDouble(4, sale.getTotalPrice());
        pstmt.setDate(5, Date.valueOf(sale.getSaleDate()));
    }
}