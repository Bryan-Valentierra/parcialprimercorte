package com.mycompany.gestionreservas;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class EliminarReservaServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idEnTexto = request.getParameter("idParaBorrar");
        int elIdQueQuieroBorrar = Integer.parseInt(idEnTexto);

        ServletContext contextoDelServlet = getServletContext();
        List<Reserva> miListaDeReservas = (List<Reserva>) contextoDelServlet.getAttribute("listaGlobalDeReservas");

        if (miListaDeReservas != null) {
            Reserva reservaParaEliminar = null;
            for (Reserva unaReserva : miListaDeReservas) {
                if (unaReserva.getIdUnico() == elIdQueQuieroBorrar) {
                    reservaParaEliminar = unaReserva;
                    break;
                }
            }
            if (reservaParaEliminar != null) {
                miListaDeReservas.remove(reservaParaEliminar);
            }
        }
        
        response.sendRedirect("ListaReservasServlet");
    }
}