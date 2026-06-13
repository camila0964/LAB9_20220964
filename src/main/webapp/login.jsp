<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>Inicio de Sesión</title>
  <style>
    body { font-family: Arial, sans-serif; display: flex; justify-content: center; align-items: center; height: 100vh; background-color: #f4f4f9; margin: 0; }
    .login-container { background: white; padding: 30px; border-radius: 8px; box-shadow: 0 4px 8px rgba(0,0,0,0.1); width: 100%; max-width: 350px; }
    .form-group { margin-bottom: 15px; }
    .form-group label { display: block; margin-bottom: 5px; font-weight: bold; }
    .form-group input { width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; }
    .btn-submit { width: 100%; padding: 10px; background-color: #0d6efd; color: white; border: none; border-radius: 4px; cursor: pointer; font-size: 16px; }
    .btn-submit:hover { background-color: #0b5ed7; }
    .error-msg { color: #dc3545; background-color: #f8d7da; padding: 10px; border-radius: 4px; margin-bottom: 15px; text-align: center; border: 1px solid #f5c2c7; }
  </style>
</head>
<body>


<div class="login-container">
  <h2 style="text-align: center; margin-top: 0;">Bienvenido</h2>

  <% if (session.getAttribute("error") != null) { %>
  <div class="error-msg">
    <%= session.getAttribute("error") %>
  </div>
  <%
      session.removeAttribute("error"); // Se borra para que no se repita con F5
    } %>

  <form action="${pageContext.request.contextPath}/login" method="POST">
    <div class="form-group">
      <label for="email">Correo Electrónico:</label>
      <input type="email" id="email" name="email" required placeholder="ejemplo@correo.com">
    </div>

    <div class="form-group">
      <label for="password">Contraseña:</label>
      <input type="password" id="password" name="password" required placeholder="********">
    </div>

    <button type="submit" class="btn-submit">Iniciar Sesión</button>
  </form>
</div>

</body>
</html>

</body>
</html>