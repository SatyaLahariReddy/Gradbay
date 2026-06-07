<%@ page import="java.sql.*" %>
<%
    String itemIdParam = request.getParameter("itemId");
    if(itemIdParam == null) {
        out.println("Invalid request.");
        return;
    }
    int itemId = Integer.parseInt(itemIdParam);

    String sellerName = "";
    String sellerEmail = "";
    String sellerPhone = "";

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection(
    "jdbc:mysql://acela.proxy.rlwy.net:37367/railway",
    "root",
    "JhUMvTKMQfTNdXikXMMjWwLOHPGDKdwk";
);

        String sql = "SELECT u.name, u.email, u.phone " +
                     "FROM items i JOIN users u ON i.seller_email = u.email " +
                     "WHERE i.id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, itemId);
        ResultSet rs = ps.executeQuery();
        if(rs.next()) {
            sellerName = rs.getString("name");
            sellerEmail = rs.getString("email");
            sellerPhone = rs.getString("phone");
        }

        rs.close();
        ps.close();
        conn.close();
    } catch(Exception e) {
        e.printStackTrace();
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Contact Seller</title>
    <link rel="stylesheet" href="browse.css">
</head>
<body>
<div class="browse-container">
    <h2>Seller Contact Details</h2>
    <p><strong>Name:</strong> <%= sellerName %></p>
    <p><strong>Email:</strong> <%= sellerEmail %></p>
    <p><strong>Phone:</strong> <%= sellerPhone %></p>
    <button onclick="location.href='BrowseServlet'">Back to Browse</button>
</div>
</body>
</html>

