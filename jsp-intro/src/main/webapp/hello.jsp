<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.time.LocalTime" %>
<!DOCTYPE html>
<html lang="fr">
<head><title>Ma première JSP</title></head>
<body>
  <%-- Commentaire JSP : il n'est PAS envoyé au navigateur --%>
  <h1>Bonjour !</h1>

  <%  // Scriptlet : du code Java
      LocalTime maintenant = LocalTime.now().withNano(0);
  %>

  <%-- Expression : la valeur est écrite dans la page --%>
  <p>Il est <%= maintenant %>.</p>
  <p>2 + 3 = <%= 2 + 3 %></p>

  <a href="index.jsp">Retour</a>
</body>
</html>
