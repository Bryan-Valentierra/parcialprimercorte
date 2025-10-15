package com.mycompany.gestionreservas;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ListaReservasServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        ServletContext contextoDelServlet = getServletContext();
        List<Reserva> miListaDeReservas = (List<Reserva>) contextoDelServlet.getAttribute("listaGlobalDeReservas");

        if (miListaDeReservas == null) {
            miListaDeReservas = new ArrayList<>();
        }

        request.setAttribute("lasReservasHechas", miListaDeReservas);
        request.getRequestDispatcher("/reservas.jsp").forward(request, response);
    }
}