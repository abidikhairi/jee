<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head><title>Formulaire</title></head>
<body>
  <form method="get" action="salut.jsp">
    <label>Votre nom : <input name="nom"></label>
    <button>Envoyer</button>
  </form>

  <% if (request.getParameter("nom") != null) { %>
    <%-- c:out échappe le HTML (protection contre les failles XSS) --%>
    <h1>Salut, <c:out value="${param.nom}"/> !</h1>
  <% } %>

  <a href="index.jsp">Retour</a>
</body>
</html>
