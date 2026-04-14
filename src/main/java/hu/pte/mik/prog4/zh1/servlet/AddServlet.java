package hu.pte.mik.prog4.zh1.servlet;

import hu.pte.mik.prog4.zh1.model.Phone;
import hu.pte.mik.prog4.zh1.service.PhoneService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class AddServlet extends HttpServlet {
    private final PhoneService phoneService = new PhoneService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String updateButton = req.getParameter("updateButton");
        Phone phone = null;

        if(updateButton != null && !updateButton.isEmpty()){
            try{
                Long id = Long.parseLong(updateButton);
                phone = phoneService.findById(id);
            }
            catch (Exception e){
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
            req.setAttribute("phone", phone);
        }

        req.getRequestDispatcher("/add.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String manufacturer = req.getParameter("manufacturer");
        String type = req.getParameter("type");
        String imei = req.getParameter("imei");

        try{
            if(req.getParameter("updateButton") != null && !req.getParameter("updateButton").isEmpty()){
                Long id = Long.parseLong(req.getParameter("updateButton"));
                this.phoneService.save(id, manufacturer, type, imei);
            }
            else{
                this.phoneService.save(null, manufacturer, type, imei);
            }
        }
        catch(Exception e){
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }

        resp.sendRedirect(req.getContextPath() + "/list");
    }
}
