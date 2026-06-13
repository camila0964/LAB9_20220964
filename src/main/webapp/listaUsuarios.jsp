<%--
  Created by IntelliJ IDEA.
  User: labtel
  Date: 12/06/2026
  Time: 19:49
  To change this template use File | Settings | File Templates.
--%>
<%@ page import="com.example.gestiongastos.beans.Usuarios" %>
<%@ page import="java.util.ArrayList" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
    <title>Usuarios</title>
</head>
<body class="container">
<h1 class="my-4">Lista de Usuarios</h1>
<a class="btn btn-primary mb-3" href="<%=request.getContextPath()%>/usuarios?action=nuevo">Registrar Nuevo Entrenador</a>

  <%
        ArrayList<Usuarios> listaUsuarios = (ArrayList<Usuarios>) request.getAttribute("usuarios");
    %>

<table class="table table-striped">
  <thead>
  <tr>
    <th>ID </th>
    <th>Nombre</th>
    <th>Apellido</th>
    <th>Dni</th>
    <th>Correo</th>
    <th>Acción</th>
  </tr>
  </thead>
  <tbody>
  <% for (Usuarios u : listaUsuarios) { %>
  <tr>
    <td><%= u.getIdUsuarios() %></td>
    <td><%= u.getNombre() %></td>
    <td><%= u.getApellido() %></td>
    <td><%= u.getDni() %></td>
    <td><%= u.getCorreo() %></td>
    <td>
      <a class="btn btn-danger btn-sm" href="<%=request.getContextPath()%>/usuarios?action=borrar&idUsuarios=<%=u.getIdUsuarios()%>" onclick="return confirm('¿Borrar usuario?')">Borrar</a>
    </td>
  </tr>
  <% } %>
  </tbody>
</table>