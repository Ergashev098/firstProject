package uz.pdp.dars7;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

public class LoginServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("login.html");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Natija</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; margin: 0; padding: 20px; background: #f5f5f5; }");
        out.println(".container { max-width: 500px; margin: 50px auto; background: white; padding: 30px; border-radius: 10px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }");
        out.println(".success { color: green; background: #e8f5e8; padding: 15px; border-radius: 5px; border-left: 4px solid green; }");
        out.println(".error { color: red; background: #ffebee; padding: 15px; border-radius: 5px; border-left: 4px solid red; }");
        out.println(".user-info { background: #f8f9fa; padding: 20px; border-radius: 5px; margin: 20px 0; }");
        out.println("a { color: #007bff; text-decoration: none; }");
        out.println("a:hover { text-decoration: underline; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");

        User user = DB.login(username, password);

        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            session.setAttribute("username", user.getUsername());

            out.println("<div class='success'>");
            out.println("<h2>Muvaffaqiyatli!</h2>");
            out.println("<p>Tizimga kirdingiz!</p>");
            out.println("</div>");

            out.println("<div class='user-info'>");
            out.println("<h3>Xush kelibsiz, " + user.getFirstName() + " " + user.getLastName() + "!</h3>");
            out.println("<p><strong>ID:</strong> " + user.getId() + "</p>");
            out.println("<p><strong>Username:</strong> " + user.getUsername() + "</p>");
            out.println("<p><strong>Email:</strong> " + user.getEmail() + "</p>");
            out.println("</div>");

            out.println("<p><a href='logout'>Chiqish</a></p>");
        } else {
            out.println("<div class='error'>");
            out.println("<h2>Xato!</h2>");
            out.println("<p>Noto'g'ri foydalanuvchi nomi yoki parol!</p>");
            out.println("</div>");
            out.println("<p><a href='login.html'>Qaytadan urinish</a></p>");
            out.println("<p><a href='register.html'>Ro'yxatdan o'tish</a></p>");
        }

        out.println("</div>");
        out.println("</body>");
        out.println("</html>");

        // LoginServlet da login qilgandan keyin admin bo'lsa admin page ga yo'naltiramiz
        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            session.setAttribute("username", user.getUsername());

            // Agar admin bo'lsa admin page ga, aks holda welcome page ga
            if ("admin".equals(user.getUsername())) {
                response.sendRedirect("admin");
            } else {
                response.sendRedirect("welcome.html");
            }
        }
    }
}