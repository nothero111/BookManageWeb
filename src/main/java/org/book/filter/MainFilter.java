package org.book.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.book.entity.User;

import java.io.IOException;

@WebFilter("/*")
public class MainFilter extends HttpFilter {
    @Override
    protected void doFilter(HttpServletRequest  req, HttpServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        String url = req.getRequestURI();
        System.out.println(url);
        if (!url.contains("/static/") && !url.endsWith("login")){
            HttpSession session = req.getSession();
            User user = (User)session.getAttribute("user");
            if (user == null)
            {
                System.out.println("aaaaa");
                res.sendRedirect("login");
                return;
            }
        }
        chain.doFilter(req, res);
    }
}
