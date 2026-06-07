import java.io.IOException;
import java.sql.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ResetPasswordServlet")
public class ResetPasswordServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false); // don't create a new one
        String email = (session != null) ? (String) session.getAttribute("resetEmail") : null;
        String newPassword = request.getParameter("password");

        if (email == null) {
            // No email in session → force login/signup
            response.getWriter().println(
                "<script>alert('Session expired or unauthorized access. Please try again.');" +
                "window.location='login.html';</script>"
            );
            return;
        }

        try {
            // DB connection
            Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection(
    "jdbc:mysql://acela.proxy.rlwy.net:37367/railway",
    "root",
    "JhUMvTKMQfTNdXikXMMjWwLOHPGDKdwk"
);

            // Update password
            PreparedStatement ps = conn.prepareStatement(
                "UPDATE users SET password=? WHERE email=?");
            ps.setString(1, newPassword);   // you can hash here for security
            ps.setString(2, email);

            int updated = ps.executeUpdate();
            if (updated > 0) {
                session.removeAttribute("resetEmail"); // clear session
                response.getWriter().println(
                    "<script>alert('Password reset successful! Please login again.');" +
                    "window.location='login.html';</script>"
                );
            } else {
                response.getWriter().println(
                    "<script>alert('Password reset failed! Try again.');" +
                    "window.location='forgot.html';</script>"
                );
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println(
                "<script>alert('Something went wrong. Please try later.');" +
                "window.location='forgot.html';</script>"
            );
        }
    }
}

