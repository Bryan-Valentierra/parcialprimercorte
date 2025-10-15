package com.mycompany.gestionreservas;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ReservaServlet extends HttpServlet {
    private static int contadorDeIds = 0;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // CORRECCIÓN ADICIONAL: Establecer la codificación de los parámetros recibidos
        request.setCharacterEncoding("UTF-8");

        String elNombreDelUsuario = request.getParameter("elNombre");
        String laFechaElegida = request.getParameter("laFechaDeReserva");
        String elLugarSeleccionado = request.getParameter("elEspacioDeTrabajo");
        String lasHorasEnTexto = request.getParameter("numeroDeHoras");

        if (elNombreDelUsuario == null || elNombreDelUsuario.isEmpty() ||
            laFechaElegida == null || laFechaElegida.isEmpty() ||
            elLugarSeleccionado == null || elLugarSeleccionado.isEmpty() ||
            lasHorasEnTexto == null || lasHorasEnTexto.isEmpty()) {
            
            // CORRECCIÓN: Añadir charset=UTF-8 aquí
            response.setContentType("text/html; charset=UTF-8");
            PrintWriter elEscritor = response.getWriter();
            elEscritor.println("<html><head><title>Error de Reserva</title><style>...</style></head><body>");
            elEscritor.println("<div class='error-message'>");
            elEscritor.println("<h2>Error: Todos los campos son obligatorios.</h2>");
            elEscritor.println("<a href='index.html'>Volver al formulario</a>");
            elEscritor.println("</div>");
            elEscritor.println("</body></html>");
            return;
        }

        int numeroDeHoras = Integer.parseInt(lasHorasEnTexto);
        ServletContext contextoDelServlet = getServletContext();
        List<Reserva> miListaDeReservas = (List<Reserva>) contextoDelServlet.getAttribute("listaGlobalDeReservas");

        if (miListaDeReservas == null) {
            miListaDeReservas = new ArrayList<>();
            contextoDelServlet.setAttribute("listaGlobalDeReservas", miListaDeReservas);
        }

        contadorDeIds++;
        Reserva nuevaReserva = new Reserva(elNombreDelUsuario, laFechaElegida, elLugarSeleccionado, numeroDeHoras, contadorDeIds);
        miListaDeReservas.add(nuevaReserva);

        // CORRECCIÓN: Añadir charset=UTF-8 aquí
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter elEscritor = response.getWriter();
        elEscritor.println("<html><head><title>Reserva Confirmada</title><style>...</style></head><body>");
        elEscritor.println("<div class='confirmation-box'>");
        elEscritor.println("<h1>¡Reserva Confirmada!</h1>");
        elEscritor.println("<p><strong>ID de Reserva:</strong> " + nuevaReserva.getIdUnico() + "</p>");
        elEscritor.println("<p><strong>Nombre:</strong> " + elNombreDelUsuario + "</p>");
        elEscritor.println("<p><strong>Fecha:</strong> " + laFechaElegida + "</p>");
        elEscritor.println("<p><strong>Espacio:</strong> " + elLugarSeleccionado + "</p>");
        elEscritor.println("<p><strong>Duración:</strong> " + numeroDeHoras + " horas</p>");
        elEscritor.println("</div>");
        elEscritor.println("<a href='ListaReservasServlet'>Ver todas las reservas</a>");
        elEscritor.println("</body></html>");
    }
}