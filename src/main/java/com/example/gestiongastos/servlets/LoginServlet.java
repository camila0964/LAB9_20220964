package com.example.gestiongastos.servlets;
import com.example.gestiongastos.beans.Usuarios;
import com.example.gestiongastos.daos.UsuariosDao;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;


@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        // Verificamos si el usuario ya tiene una sesión activa.
        HttpSession session = request.getSession(false);

        if (session != null && session.getAttribute("usuarioLogueado") != null) {
            // Si ya está logueado, no mostramos el login de nuevo. Lo redirigimos a la vista de Usuarios
            response.sendRedirect(request.getContextPath() + "/usuarios");
            return;
        }

        // Si no está logueado, le mostramos la página JSP del formulario.
        RequestDispatcher dispatcher = request.getRequestDispatcher("login.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        // Capturar los datos que el usuario escribió en los <input> del formulario
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Instanciamos el DAO y llamamos a nuestro método de validación
        UsuariosDao usuarioDao = new UsuariosDao();
        Usuarios usuario = usuarioDao.validarUsuarioPasswordHashed(email, password);

        // Evaluamos el resultado de la base de datos
        if (usuario != null) {

            // Se crea una nueva sesión.
            HttpSession session = request.getSession();

            // Guardamos el objeto entero del usuario en la sesión bajo el nombre "usuarioLogueado"
            session.setAttribute("usuarioLogueado", usuario);

            // Redirigimos a la página de usuarios.
            response.sendRedirect(request.getContextPath() + "/usuarios");

        } else {
            // LOGIN FALLIDO

            // Guardamos el error en la sesión
            HttpSession session = request.getSession();
            session.setAttribute("error", "Correo o contraseña incorrectos.");

            // Redirigimos usando sendRedirect en lugar de forward
            response.sendRedirect(request.getContextPath() + "/login");
        }
    }
}