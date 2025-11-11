package uz.pdp.dars7;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.net.URLEncoder;

public class RegisterServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("register.html");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String repassword = request.getParameter("repassword");

        // Validatsiya
        if (!password.equals(repassword)) {
            response.sendRedirect("register.html?error=" + URLEncoder.encode("Parollar mos kelmadi!", "UTF-8"));
            return;
        }

        if (password.length() < 6) {
            response.sendRedirect("register.html?error=" + URLEncoder.encode("Parol kamida 6 ta belgidan iborat bo'lishi kerak!", "UTF-8"));
            return;
        }

        if (DB.findByUsername(username) != null) {
            response.sendRedirect("register.html?error=" + URLEncoder.encode("Bu foydalanuvchi nomi band!", "UTF-8"));
            return;
        }

        if (DB.findByEmail(email) != null) {
            response.sendRedirect("register.html?error=" + URLEncoder.encode("Bu email band!", "UTF-8"));
            return;
        }

        // Yangi user yaratish
        User user = new User();
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(password);

        // Database ga saqlash
        if (DB.registerUser(user)) {
            // Muvaffaqiyatli ro'yxatdan o'tish - success.html ga redirect
            String redirectURL = "success.html?" +
                    "firstName=" + URLEncoder.encode(firstName, "UTF-8") +
                    "&lastName=" + URLEncoder.encode(lastName, "UTF-8") +
                    "&username=" + URLEncoder.encode(username, "UTF-8") +
                    "&email=" + URLEncoder.encode(email, "UTF-8") +
                    "&userId=" + user.getId();
            response.sendRedirect(redirectURL);
        } else {
            response.sendRedirect("register.html?error=" + URLEncoder.encode("Ro'yxatdan o'tishda xatolik!", "UTF-8"));
        }
    }
}