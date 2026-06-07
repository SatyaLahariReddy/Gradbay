<%@ page import="java.sql.*" %>
<%
    String seller = request.getParameter("seller");
    String buyer = (String) session.getAttribute("userEmail");

    if (buyer == null) {
        response.sendRedirect("login.html");
        return;
    }

    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
%>
<html>
<head>
  <title>Messenger</title>
  <style>
    .chat-box { border:1px solid #ccc; padding:10px; max-width:600px; height:400px; overflow-y:scroll; margin-bottom:10px; }
    .chat-msg { margin:5px 0; }
  </style>
</head>
<body>
  <h2>Chat with <%= seller %></h2>

  <div class="chat-box">
  <%
      try {
          Class.forName("com.mysql.cj.jdbc.Driver");
         Connection conn = DriverManager.getConnection(
    "jdbc:mysql://acela.proxy.rlwy.net:37367/railway",
    "root",
    "JhUMvTKMQfTNdXikXMMjWwLOHPGDKdwk";
);

          String sql = "SELECT * FROM messages " +
                       "WHERE (sender_email=? AND receiver_email=?) " +
                       "   OR (sender_email=? AND receiver_email=?) " +
                       "ORDER BY sent_at ASC";
          ps = conn.prepareStatement(sql);
          ps.setString(1, buyer);
          ps.setString(2, seller);
          ps.setString(3, seller);
          ps.setString(4, buyer);

          rs = ps.executeQuery();

          while (rs.next()) {
  %>
      <div class="chat-msg">
        <b><%= rs.getString("sender_email") %>:</b>
        <%= rs.getString("message") %>
      </div>
  <%
          }
      } catch (Exception e) {
          out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
      } finally {
          if (rs != null) try { rs.close(); } catch (Exception ignore) {}
          if (ps != null) try { ps.close(); } catch (Exception ignore) {}
          if (conn != null) try { conn.close(); } catch (Exception ignore) {}
      }
  %>
  </div>

  <form action="MessengerServlet" method="post">
 
      <input type="hidden" name="receiver" value="<%= seller %>">
      <input type="text" name="message" placeholder="Type message..." required style="width:70%;">
      <button type="submit">Send</button>
  </form>
</body>
</html>



