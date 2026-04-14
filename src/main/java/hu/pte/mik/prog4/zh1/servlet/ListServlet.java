package hu.pte.mik.prog4.zh1.servlet;

import hu.pte.mik.prog4.zh1.model.Phone;
import hu.pte.mik.prog4.zh1.service.PhoneService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class ListServlet extends HttpServlet {
    private final PhoneService phoneService = new PhoneService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Phone> phoneList = phoneService.findAll();

        req.setAttribute("phoneList", phoneList);
        req.getRequestDispatcher("/list.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String deleteButton = req.getParameter("deleteButton");
        if(deleteButton != null){
            Long id = Long.parseLong(deleteButton);
            phoneService.delete(id);

            resp.sendRedirect(req.getContextPath() + "/list");
        }

        String favouriteButton = req.getParameter("favouriteButton");
        if(favouriteButton != null){
            Cookie favouritePhoneCookie = new Cookie("favouritePhone", URLEncoder.encode(favouriteButton, StandardCharsets.UTF_8));

            resp.addCookie(favouritePhoneCookie);
            resp.sendRedirect(req.getContextPath() + "/list");
        }
    }
}
