<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.mycompany.gestionreservas.Reserva" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Lista de Reservas</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #1a1a1a;
            color: #f0f0f0;
            margin: 0;
            padding: 20px;
            display: flex;
            flex-direction: column;
            align-items: center;
            min-height: 100vh;
        }
        h1 {
            color: #00bcd4;
            margin-bottom: 30px;
        }
        table {
            width: 100%;
            max-width: 800px;
            border-collapse: collapse;
            margin-bottom: 30px;
            background-color: #2a2a2a;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.4);
            border-radius: 8px;
            overflow: hidden;
        }
        th, td {
            padding: 15px;
            text-align: left;
            border-bottom: 1px solid #444;
        }
        th {
            background-color: #3a3a3a;
            color: #00bcd4;
            font-weight: bold;
        }
        tr:nth-child(even) {
            background-color: #2e2e2e;
        }
        tr:hover {
            background-color: #383838;
        }
        form {
            display: inline-block;
        }
        input[type="submit"] {
            background-color: #e57373;
            color: white;
            padding: 8px 12px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 14px;
            transition: background-color 0.3s ease;
        }
        input[type="submit"]:hover {
            background-color: #d32f2f;
        }
        a {
            color: #00bcd4;
            text-decoration: none;
            padding: 10px 15px;
            background-color: #3a3a3a;
            border-radius: 4px;
            transition: background-color 0.3s ease;
        }
        a:hover {
            background-color: #4a4a4a;
        }
    </style>
</head>
<body>
    <h1>Reservas Actuales</h1>
    <table>
        <thead>
            <tr>
                <th>Nombre del Usuario</th>
                <th>Fecha</th>
                <th>Espacio Reservado</th>
                <th>Duración (Horas)</th>
                <th>Acción</th>
            </tr>
        </thead>
        <tbody>
            <% 
                List<Reserva> laLista = (List<Reserva>) request.getAttribute("lasReservasHechas");
                if (laLista != null && !laLista.isEmpty()) {
                    for (Reserva unaReserva : laLista) {
            %>
            <tr>
                <td><%= unaReserva.getNombreDelAmigo() %></td>
                <td><%= unaReserva.getFechaDeLaReserva() %></td>
                <td><%= unaReserva.getTipoDeEspacio() %></td>
                <td><%= unaReserva.getCantidadDeHoras() %></td>
                <td>
                    <form action="EliminarReservaServlet" method="post">
                        <input type="hidden" name="idParaBorrar" value="<%= unaReserva.getIdUnico() %>">
                        <input type="submit" value="Eliminar">
                    </form>
                </td>
            </tr>
            <% 
                    }
                } else {
            %>
            <tr>
                <td colspan="5" style="text-align: center;">No hay reservas todavía.</td>
            </tr>
            <% 
                }
            %>
        </tbody>
    </table>
    <a href="index.html">Hacer una nueva reserva</a>
</body>
</html>