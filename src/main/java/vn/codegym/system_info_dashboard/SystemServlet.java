package vn.codegym.systeminfo;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@WebServlet("/system-info")
public class SystemServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Lấy thông tin trình duyệt và hệ điều hành từ header User-Agent
        String userAgent = request.getHeader("User-Agent");

        // Lấy ngôn ngữ trình duyệt từ header Accept-Language
        String language = request.getHeader("Accept-Language");

        // Lấy thời gian hiện tại của server
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String serverTime = now.format(formatter);

        // Thiết lập kiểu dữ liệu trả về là HTML
        response.setContentType("text/html;charset=UTF-8");

        // Dùng HttpServletResponse để trả giao diện HTML về trình duyệt
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>System Info Result</title>");
        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");
        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css' rel='stylesheet'>");
        out.println("</head>");
        out.println("<body class='bg-light'>");

        out.println("<div class='container py-5'>");
        out.println("<div class='row justify-content-center'>");
        out.println("<div class='col-lg-10'>");

        out.println("<div class='card shadow rounded-4 border-0'>");
        out.println("<div class='card-body p-4'>");

        out.println("<h2 class='text-primary fw-bold mb-4'>");
        out.println("<i class='bi bi-info-circle-fill me-2'></i>");
        out.println("Thông tin hệ thống");
        out.println("</h2>");

        out.println("<table class='table table-bordered table-hover'>");
        out.println("<thead class='table-primary'>");
        out.println("<tr>");
        out.println("<th>Tên thông tin</th>");
        out.println("<th>Giá trị</th>");
        out.println("</tr>");
        out.println("</thead>");
        out.println("<tbody>");

        out.println("<tr>");
        out.println("<td>User-Agent</td>");
        out.println("<td>" + userAgent + "</td>");
        out.println("</tr>");

        out.println("<tr>");
        out.println("<td>Accept-Language</td>");
        out.println("<td>" + language + "</td>");
        out.println("</tr>");

        out.println("<tr>");
        out.println("<td>Server Time</td>");
        out.println("<td>" + serverTime + "</td>");
        out.println("</tr>");

        out.println("</tbody>");
        out.println("</table>");

        out.println("<a href='/' class='btn btn-outline-primary rounded-pill'>");
        out.println("<i class='bi bi-arrow-left me-1'></i>");
        out.println("Quay lại");
        out.println("</a>");

        out.println("</div>");
        out.println("</div>");

        out.println("</div>");
        out.println("</div>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }
}