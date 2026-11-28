/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fa26.order;

import fa26.shopping.Cart;
import fa26.shopping.Product;
import fa26.utils.DBUtils;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
        
public class OrderDAO {

    private static final String CHECK_STOCK =
            "SELECT quantity FROM tblProducts WHERE id = ?";
    private static final String INSERT_ORDER =
            "INSERT INTO tblOrder(uID, orderDate, total, status) VALUES(?, GETDATE(), ?, 1)";
    private static final String INSERT_DETAIL =
            "INSERT INTO tblOrderDetail(orderID, productID, quantity, price) VALUES(?, ?, ?, ?)";
    private static final String UPDATE_QUANTITY =
            "UPDATE tblProducts SET quantity = quantity - ? WHERE id = ?";

    // Bước 4: kiểm tra tồn kho.
    // Trả về mô tả sản phẩm ĐẦU TIÊN không đủ hàng, hoặc null nếu tất cả đều đủ.
    public String checkStock(Cart cart) throws Exception {
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = DBUtils.getConnection();
            ptm = conn.prepareStatement(CHECK_STOCK);
            for (Product p : cart.getCart().values()) {
                ptm.setInt(1, p.getId());
                rs = ptm.executeQuery();
                if (rs.next()) {
                    int inStock = rs.getInt("quantity");
                    if (inStock < p.getQuantity()) {
                        return p.getName() + " (còn " + inStock + ", cần " + p.getQuantity() + ")";
                    }
                } else {
                    return p.getName() + " (không còn tồn tại)";
                }
                rs.close();
            }
        } finally {
            if (rs != null) rs.close();
            if (ptm != null) ptm.close();
            if (conn != null) conn.close();
        }
        return null;
    }

    // Bước 5: thực hiện checkout trong 1 transaction.
    // 5.1 insert tblOrder, 5.2 insert tblOrderDetail, 5.3 update tblProducts.
    public boolean checkout(String uID, Cart cart) throws Exception {
        Connection conn = null;
        PreparedStatement ptmOrder = null;
        PreparedStatement ptmDetail = null;
        PreparedStatement ptmUpdate = null;
        ResultSet rsKey = null;
        boolean success = false;
        try {
            double total = 0;
            for (Product p : cart.getCart().values()) {
                total += p.getPrice() * p.getQuantity();
            }

            conn = DBUtils.getConnection();
            conn.setAutoCommit(false); // bắt đầu transaction

            // 5.1 thêm vào tblOrder, lấy orderID vừa sinh
            ptmOrder = conn.prepareStatement(INSERT_ORDER, Statement.RETURN_GENERATED_KEYS);
            ptmOrder.setString(1, uID);
            ptmOrder.setDouble(2, total);
            ptmOrder.executeUpdate();
            rsKey = ptmOrder.getGeneratedKeys();
            int orderID = 0;
            if (rsKey.next()) {
                orderID = rsKey.getInt(1);
            }

            // 5.2 + 5.3 cho từng sản phẩm trong giỏ
            ptmDetail = conn.prepareStatement(INSERT_DETAIL);
            ptmUpdate = conn.prepareStatement(UPDATE_QUANTITY);
            for (Product p : cart.getCart().values()) {
                // 5.2 thêm vào tblOrderDetail
                ptmDetail.setInt(1, orderID);
                ptmDetail.setInt(2, p.getId());
                ptmDetail.setInt(3, p.getQuantity());
                ptmDetail.setDouble(4, p.getPrice());
                ptmDetail.addBatch();

                // 5.3 trừ số lượng trong tblProducts
                ptmUpdate.setInt(1, p.getQuantity());
                ptmUpdate.setInt(2, p.getId());
                ptmUpdate.addBatch();
            }
            ptmDetail.executeBatch();
            ptmUpdate.executeBatch();

            conn.commit(); // tất cả OK -> lưu
            success = true;
        } catch (Exception e) {
            if (conn != null) conn.rollback(); // có lỗi -> hủy toàn bộ
            throw e;
        } finally {
            if (conn != null) conn.setAutoCommit(true);
            if (rsKey != null) rsKey.close();
            if (ptmOrder != null) ptmOrder.close();
            if (ptmDetail != null) ptmDetail.close();
            if (ptmUpdate != null) ptmUpdate.close();
            if (conn != null) conn.close();
        }
        return success;
    }

}
