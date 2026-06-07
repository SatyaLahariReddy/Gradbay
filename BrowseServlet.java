

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import gradbay.model.Item;

@WebServlet("/BrowseServlet")
public class BrowseServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Item> items = new ArrayList<>();

        try {
            // Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(
    "jdbc:mysql://acela.proxy.rlwy.net:37367/railway",
    "root",
    "JhUMvTKMQfTNdXikXMMjWwLOHPGDKdwk"
);

            // Fixed SQL: select all required columns + LEFT JOIN for seller info
            String sql = "SELECT i.id, i.item_name, i.price, i.category, i.item_condition, i.description, i.image_path, i.seller_email, " +
                         "u.name AS seller_name, u.phone AS seller_phone " +
                         "FROM items i LEFT JOIN users u ON i.seller_email = u.email " +
                         "ORDER BY i.created_at DESC";

            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                // Handle possible NULL seller info
                String sellerName = (rs.getString("seller_name") != null) ? rs.getString("seller_name") : "N/A";
                String sellerPhone = (rs.getString("seller_phone") != null) ? rs.getString("seller_phone") : "N/A";

                Item item = new Item(
                        rs.getInt("id"),
                        rs.getString("item_name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getString("item_condition"),
                        rs.getString("description"),
                        rs.getString("image_path"),
                        rs.getString("seller_email"),
                        sellerName,
                        sellerPhone
                );

                items.add(item);
            }

            // Close connections
            rs.close();
            pst.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Pass list to JSP
        request.setAttribute("items", items);
        request.getRequestDispatcher("browse.jsp").forward(request, response);
    }
}











