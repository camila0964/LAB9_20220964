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
import java.util.ArrayList;
@WebServlet(name = "UsuariosServlet", urlPatterns = {"/usuarios"})
public class UsuariosServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String action = request.getParameter("action") == null ? "lista" : request.getParameter("action");

        // Protección de ruta
        HttpSession session = request.getSession(false); // Obtenemos la sesión actual sin crear una nueva

        // Validamos que la sesión exista y que el objeto "usuarioLogueado" esté dentro
        if (session == null || session.getAttribute("usuarioLogueado") == null) {
            // Si intenta entrar sin iniciar sesión, lo pateamos de vuelta al login
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        // Si pasa la validación, obtenemos el usuario de la sesión
        Usuarios usuario = (Usuarios) session.getAttribute("usuarioLogueado");

        // Solicitamos los datos a MySQL
        UsuariosDao usuariosDao = new UsuariosDao();
        ArrayList<Usuarios> listaUsuarios = usuariosDao.listarUsuarios(usuario.getIdUsuarios());



        switch (action) {
            case "lista":

                // Almacenamos el resultado en el scope del request para que la vista lo procese
                request.setAttribute("usuarios", listaUsuarios);

                // Finalmente, enviamos a la vista donde se muestran los usuarios
                RequestDispatcher dispatcher = request.getRequestDispatcher("listaUsuarios.jsp");
                dispatcher.forward(request, response);
                break;




            case "borrar":

                int idBorrar = Integer.parseInt(request.getParameter("idUsuarios"));
                usuariosDao.borrarUsuario(idBorrar);
                response.sendRedirect("usuarios?action=lista");
                break;

        }

    }


}