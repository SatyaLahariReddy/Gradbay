<%@ page import="gradbay.model.Item, java.util.List" %>
<%
    List<Item> items = (List<Item>) request.getAttribute("items");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>GradBay - Browse Items</title>
    <link rel="stylesheet" href="browse.css">
</head>
<body>
    <nav class="navbar">
        <div class="logo">GradBay</div>
        <ul class="nav-links">
            <li><a href="index.html">Home</a></li>
            <li><a href="sell.html">Sell</a></li>
            <li><a class="active" href="BrowseServlet">Browse Items</a></li>
        </ul>
    </nav>

    <div class="browse-container">
        <h2>Browse Items</h2>
        <div class="items-grid">
            <%
                if (items != null && !items.isEmpty()) {
                    for (Item item : items) {
            %>
                <div class="item-card" data-category="<%= item.getCategory() %>">
                    <img src="<%= (item.getImagePath() != null && !item.getImagePath().isEmpty()) ? item.getImagePath() : "default.jpg" %>" 
                         alt="<%= item.getItemName() %>">
                    <h3><%= item.getItemName() %></h3>
                    <p>₹<%= String.format("%.2f", item.getPrice()) %></p>
                    <p>Condition: <%= item.getCondition() %></p>
                    <p><%= item.getDescription() %></p>
                    
                    <button onclick="location.href='contactSeller.jsp?itemId=<%= item.getId() %>'">
                        Contact Seller
                    </button>
                </div>
            <%
                    }
                } else {
            %>
                <p>No items available.</p>
            <%
                }
            %>
        </div>
    </div>
</body>
</html>



