package com.restaurante.eloskar_whit_lib.controller.Productos;

import com.restaurante.eloskar_lib.services.ProductoService;
import com.restaurante.eloskar_lib.util.Seguridad;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "SrvActualizarDispProducto", value = "/SrvActualizarDispProducto")
public class SrvActualizarDispProducto extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!Seguridad.verificarAccesoAdmin(request, response)) {
            return;
        }

        int id = Integer.parseInt(request.getParameter("id"));
        boolean disponible = !Boolean.parseBoolean(request.getParameter("disponible"));

        ProductoService service = new ProductoService();
        if (service.actualizarDispProd(id, disponible)){
            response.setContentType("text/html");
            response.getWriter().write("<script>alert('Disponibilidad producto actualizado con éxito'); " +
                    "window.location='SrvBuscarProducto';</script>");
        }
    }
}