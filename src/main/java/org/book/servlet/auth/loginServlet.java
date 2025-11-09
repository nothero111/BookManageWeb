package org.book.servlet.auth;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import org.book.service.Impl.UserServiceImpl;
import org.book.service.UserService;
import org.book.utils.ThymeleafUtil;
import org.thymeleaf.context.Context;

@WebServlet("/login")
public class loginServlet extends HttpServlet {
    UserService service;
    @Override
    public void init() throws ServletException {
        service = new UserServiceImpl();
    }

    public void doGet(jakarta.servlet.http.HttpServletRequest request, jakarta.servlet.http.HttpServletResponse response)
            throws ServletException, java.io.IOException {
        Cookie[] cookies = request.getCookies();
        if (cookies != null){
            String username = null;
            String password = null;
            for (Cookie cookie : cookies){
                if (cookie.getName().equals("username")) username = cookie.getValue();
                if (cookie.getName().equals("password")) password = cookie.getValue();
            }
            if(username != null && password != null){
                if (service.auth(username, password, request.getSession())){
                    response.sendRedirect("index");
                    return;
                }
            }
        }
        Context context = new Context();
        if (request.getSession().getAttribute("login-failure") != null){
            context.setVariable("failure", true);
            request.getSession().removeAttribute("login-failure");
        }
        if (request.getSession().getAttribute("user") != null){
            response.sendRedirect("index");
            return;
        }
        ThymeleafUtil.process("login.html", context,response.getWriter());
    }

    public void doPost(jakarta.servlet.http.HttpServletRequest request, jakarta.servlet.http.HttpServletResponse response)
            throws ServletException, java.io.IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String remember = request.getParameter("remember-me");
        if (service.auth(username, password, request.getSession())){
            if (remember != null){
                Cookie cookie_username = new Cookie("username", username);
                cookie_username.setMaxAge(60 * 60 * 24 *7);
                Cookie cookie_password = new Cookie("password", password);
                cookie_password.setMaxAge(60 * 60 * 24 *7);
                response.addCookie(cookie_username);
                response.addCookie(cookie_password);
            }
            response.sendRedirect("index");
        }else{
            // 添加一个表示，告诉doGet方法，这次请求是由于登录失败请求的
            request.getSession().setAttribute("login-failure", true);
            this.doGet(request, response);
        }
    }
}
