package com.restaurante.eloskar_whit_lib.controller.Usuarios;

import com.restaurante.eloskar_lib.DTO.UsuarioDTO;
import com.restaurante.eloskar_lib.services.UsuarioService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "SrvAgregarUsuario", value = "/SrvAgregarUsuario")
public class SrvAgregarUsuario extends HttpServlet {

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
        UsuarioDTO dto = new UsuarioDTO();
        dto.setDni(request.getParameter("dni"));
        dto.setCel(request.getParameter("celular"));
        dto.setNombre(request.getParameter("nombre"));
        dto.setCorreo(request.getParameter("correo"));
        dto.setPassword(request.getParameter("password"));

        String origen = request.getParameter("origen");
        String redirectURL;

        if ("publico".equalsIgnoreCase(origen)) {
            redirectURL = request.getContextPath() + "/jsp/eloskarJSP/login/login.jsp"; // Volver a login
        } else {
            redirectURL = "SrvBuscarUsuario"; // Mantenerse en dashboard
        }

        UsuarioService service = new UsuarioService();
        if (service.insertarU(dto)){
            response.setContentType("text/html");
            response.getWriter().write("<script>alert('Usuario registrado con éxito'); " +
                    "window.location='" + redirectURL + "';</script>");
        }
    }
}
