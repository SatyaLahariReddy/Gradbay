import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

@WebServlet("/SellServlet")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2,  // 2MB
    maxFileSize = 1024 * 1024 * 10,       // 10MB
    maxRequestSize = 1024 * 1024 * 50     // 50MB
)
public class SellServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String UPLOAD_DIR = "uploads";

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // ✅ Check if user is logged in
        HttpSession session = request.getSession(false);
        String sellerEmail = (session != null) ? (String) session.getAttribute("userEmail") : null;
        if (sellerEmail == null) {
            response.sendRedirect("login.html");
            return;
        }

        try {
            String itemName = request.getParameter("itemName");
            String category = request.getParameter("category");
            double price = Double.parseDouble(request.getParameter("price"));
            String condition = request.getParameter("condition");
            String description = request.getParameter("description");

            Part filePart = request.getPart("image");
            String fileName = getFileName(filePart);

            String uploadPath = getServletContext().getRealPath("") + File.separator + UPLOAD_DIR;
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) uploadDir.mkdir();

            String dbFilePath = "uploads/default.png"; // default
            if (!fileName.isEmpty()) {
                fileName = System.currentTimeMillis() + "_" + fileName; // unique name
                filePart.write(uploadPath + File.separator + fileName);
                dbFilePath = UPLOAD_DIR + "/" + fileName;
            }

            // DB connection
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
    "jdbc:mysql://acela.proxy.rlwy.net:37367/railway",
    "root",
    "JhUMvTKMQfTNdXikXMMjWwLOHPGDKdwk"
);

            String sql = "INSERT INTO items (item_name, category, price, item_condition, description, image_path, seller_email) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, itemName);
            pst.setString(2, category);
            pst.setDouble(3, price);
            pst.setString(4, condition);
            pst.setString(5, description);
            pst.setString(6, dbFilePath);
            pst.setString(7, sellerEmail);

            pst.executeUpdate();
            con.close();

            // Redirect with success status
            response.sendRedirect("sell.html?status=success");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("sell.html?status=error");
        }
    }

    // Helper to extract file name
    private String getFileName(Part part) {
        String contentDisp = part.getHeader("content-disposition");
        for (String s : contentDisp.split(";")) {
            if (s.trim().startsWith("filename")) {
                return new File(s.substring(s.indexOf("=") + 2, s.length() - 1)).getName();
            }
        }
        return "";
    }
}


