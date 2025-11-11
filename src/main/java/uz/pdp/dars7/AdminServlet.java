package uz.pdp.dars7;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;

public class AdminServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Admin Panel</title>");
        out.println("<style>");
        out.println("* { margin: 0; padding: 0; box-sizing: border-box; font-family: Arial, sans-serif; }");
        out.println("body { background: #f5f5f5; min-height: 100vh; }");
        out.println(".admin-header { background: #2c3e50; color: white; padding: 20px; }");
        out.println(".admin-nav { display: flex; justify-content: space-between; align-items: center; }");
        out.println(".admin-title { font-size: 24px; font-weight: bold; }");
        out.println(".admin-user { display: flex; align-items: center; gap: 10px; }");
        out.println(".admin-container { max-width: 1200px; margin: 0 auto; padding: 20px; }");
        out.println(".stats-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(250px, 1fr)); gap: 20px; margin-bottom: 30px; }");
        out.println(".stat-card { background: white; padding: 25px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); text-align: center; border-left: 5px solid #3498db; }");
        out.println(".stat-number { font-size: 36px; font-weight: bold; color: #2c3e50; margin-bottom: 10px; }");
        out.println(".stat-label { color: #7f8c8d; font-size: 14px; }");
        out.println(".users-table { background: white; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); overflow: hidden; }");
        out.println("table { width: 100%; border-collapse: collapse; }");
        out.println("th { background: #34495e; color: white; padding: 15px; text-align: left; }");
        out.println("td { padding: 15px; border-bottom: 1px solid #ecf0f1; }");
        out.println("tr:hover { background: #f8f9fa; }");
        out.println(".btn { padding: 8px 15px; border: none; border-radius: 5px; cursor: pointer; font-size: 12px; }");
        out.println(".btn-edit { background: #3498db; color: white; }");
        out.println(".btn-delete { background: #e74c3c; color: white; }");
        out.println(".logout-btn { background: #e74c3c; color: white; padding: 8px 15px; border: none; border-radius: 5px; cursor: pointer; text-decoration: none; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");

        // Header
        out.println("<div class='admin-header'>");
        out.println("<div class='admin-nav'>");
        out.println("<div class='admin-title'>Admin Panel</div>");
        out.println("<div class='admin-user'>");
        out.println("<span>Salom, Admin!</span>");
        out.println("<a href='logout' class='logout-btn'>Chiqish</a>");
        out.println("</div>");
        out.println("</div>");
        out.println("</div>");

        out.println("<div class='admin-container'>");

        // Statistika kartalari
        out.println("<div class='stats-grid'>");
        out.println("<div class='stat-card'>");
        out.println("<div class='stat-number'>" + DB.getAllUsers().size() + "</div>");
        out.println("<div class='stat-label'>Jami Foydalanuvchilar</div>");
        out.println("</div>");
        out.println("<div class='stat-card'>");
        out.println("<div class='stat-number'>" + (DB.getAllUsers().size() > 0 ? DB.getAllUsers().size() - 1 : 0) + "</div>");
        out.println("<div class='stat-label'>Oddiy Foydalanuvchilar</div>");
        out.println("</div>");
        out.println("<div class='stat-card'>");
        out.println("<div class='stat-number'>1</div>");
        out.println("<div class='stat-label'>Adminlar</div>");
        out.println("</div>");
        out.println("</div>");

        // Foydalanuvchilar jadvali
        out.println("<div class='users-table'>");
        out.println("<table>");
        out.println("<thead>");
        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Ism</th>");
        out.println("<th>Familiya</th>");
        out.println("<th>Username</th>");
        out.println("<th>Email</th>");
        out.println("<th>Amallar</th>");
        out.println("</tr>");
        out.println("</thead>");
        out.println("<tbody>");

        Map<String, User> users = DB.getAllUsers();
        for (User u : users.values()) {
            out.println("<tr>");
            out.println("<td>" + u.getId() + "</td>");
            out.println("<td>" + u.getFirstName() + "</td>");
            out.println("<td>" + u.getLastName() + "</td>");
            out.println("<td>" + u.getUsername() + ("admin".equals(u.getUsername()) ? " (Admin)" : "") + "</td>");
            out.println("<td>" + u.getEmail() + "</td>");
            out.println("<td>");
            if (!"admin".equals(u.getUsername())) {
                out.println("<button class='btn btn-edit' onclick='editUser(" + u.getId() + ")'>Tahrirlash</button>");
                out.println("<button class='btn btn-delete' onclick='deleteUser(\"" + u.getUsername() + "\")'>O'chirish</button>");
            } else {
                out.println("<span style='color: #7f8c8d;'>Admin</span>");
            }
            out.println("</td>");
            out.println("</tr>");
        }

        out.println("</tbody>");
        out.println("</table>");
        out.println("</div>");

        out.println("</div>");

        out.println("<script>");
        out.println("function editUser(userId) {");
        out.println("alert('Tahrirlash funksiyasi: ' + userId);");
        out.println("}");
        out.println("function deleteUser(username) {");
        out.println("if (confirm('Rostan ham \"' + username + '\" foydalanuvchisini o'chirmoqchimisiz?')) {");
        out.println("alert('O'chirish funksiyasi: ' + username);");
        out.println("}");
        out.println("}");
        out.println("</script>");
        out.println("</body>");
        out.println("</html>");
    }
}