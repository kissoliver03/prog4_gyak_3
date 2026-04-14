package hu.pte.mik.prog4.zh1.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Arrays;
import java.util.Optional;

public class Filter extends HttpFilter {
    @Override
    protected void doFilter(HttpServletRequest req, HttpServletResponse res, FilterChain chain) throws IOException, ServletException {
        String imei = req.getParameter("imei");

        if(req.getMethod().equals("POST")){
            if(imei == null || imei.trim().isEmpty()){
                res.sendError(HttpServletResponse.SC_BAD_REQUEST, "The IMEI parameter is required!");
                return;
            }
        }

        chain.doFilter(req, res);
    }
}
