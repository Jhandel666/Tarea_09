package com.miempresa.recursividad;

import java.io.IOException;
import java.math.BigInteger;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "FactorialServlet", urlPatterns = {"/factorial"})
public class FactorialServlet extends HttpServlet {

    private BigInteger factorial(int n) {
        if (n <= 1) return BigInteger.ONE;
        return BigInteger.valueOf(n).multiply(factorial(n - 1));
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String numeroParam = request.getParameter("numero");

        if (numeroParam != null && !numeroParam.isEmpty()) {
            int numero = Integer.parseInt(numeroParam);
            BigInteger resultado = factorial(numero);

            response.sendRedirect("index.html?numero=" + numero + "&resultado=" + resultado.toString());
        } else {
            response.sendRedirect("index.html");
        }
    }
}

