import java.io.IOException;
import java.sql.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ForgotPasswordServlet")
public class ForgotPasswordServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String email = request.getParameter("email");

        try {
            // Load driver
            Class.forName("com.mysql.cj.jdbc.Driver");
           Connection conn = DriverManager.getConnection(
    "jdbc:mysql://acela.proxy.rlwy.net:37367/railway",
    "root",
    "JhUMvTKMQfTNdXikXMMjWwLOHPGDKdwk";
);

            // Check if email exists
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM users WHERE email=?");
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // ✅ Email exists → Allow reset
                HttpSession session = request.getSession();
                session.setAttribute("resetEmail", email);
                response.sendRedirect("resetpassword.html");
            } else {
                // ❌ Email not found → Ask to sign up
                response.getWriter().println(
                    "<script>alert('Email not registered! Please sign up first.');" +
                    "window.location='signup.html';</script>"
                );
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println(
                "<script>alert('Something went wrong. Try again later.');" +
                "window.location='forgot.html';</script>"
            );
        }
    }
}



