package org.book.servlet.pages;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import org.book.entity.User;
import org.book.service.BookService;
import org.book.service.Impl.BookServiceImpl;
import org.book.utils.ThymeleafUtil;
import org.thymeleaf.context.Context;

import java.util.ArrayList;

@WebServlet("/books")
public class BookServlet extends HttpServlet {
    BookService service;

    @Override
    public void init() throws ServletException {
        service = new BookServiceImpl();
    }

    public void doGet(jakarta.servlet.http.HttpServletRequest request, jakarta.servlet.http.HttpServletResponse response)
            throws jakarta.servlet.ServletException, java.io.IOException {
        Context context = new Context();
        User user = (User) request.getSession().getAttribute("user");
        context.setVariable("nickname", user.getNickname());
        context.setVariable("book_list", service.getBookList().keySet());
        context.setVariable("book_list_status", new ArrayList<>(service.getBookList().values()));

        ThymeleafUtil.process("books.html", context, response.getWriter());
    }
}
