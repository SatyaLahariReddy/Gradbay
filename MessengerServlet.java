

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/MessengerServlet")
public class MessengerServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        String sender = (session != null) ? (String) session.getAttribute("userEmail") : null;

        if (sender == null) {
            response.sendRedirect("login.html");
            return;
        }

        String receiver = request.getParameter("receiver");
        String message = request.getParameter("message");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection(
    "jdbc:mysql://acela.proxy.rlwy.net:37367/railway",
    "root",
    "JhUMvTKMQfTNdXikXMMjWwLOHPGDKdwk"
);

            String sql = "INSERT INTO messages (sender_email, receiver_email, message, sent_at) " +
                         "VALUES (?, ?, ?, NOW())";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, sender);
            ps.setString(2, receiver);
            ps.setString(3, message);
            ps.executeUpdate();

            ps.close();
            conn.close();

            response.sendRedirect("messenger.jsp?seller=" + receiver);

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}


