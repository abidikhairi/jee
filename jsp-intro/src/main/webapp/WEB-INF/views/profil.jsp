<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="fr">
<head><title>Profil</title></head>
<body>
  <h1>Profil de ${prenom}</h1>
  <p>Âge : ${age} ans</p>
  <p>${age >= 18 ? "Majeur" : "Mineur"}</p>
  <a href="${pageContext.request.contextPath}/">Retour</a>
</body>
</html>
