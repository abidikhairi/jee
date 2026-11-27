<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="fr">
<head><title>Table de multiplication</title></head>
<body>
  <h1>Table de 7</h1>
  <ul>
    <% for (int i = 1; i <= 10; i++) { %>
      <li>7 &times; <%= i %> = <%= 7 * i %></li>
    <% } %>
  </ul>
  <a href="index.jsp">Retour</a>
</body>
</html>
