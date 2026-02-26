<%--
  Created by IntelliJ IDEA.
  User: LENOVO
  Date: 25/02/2026
  Time: 22:54
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
  <title>Inscription</title>
</head>
<body>

<h2>Inscription</h2>

<form action="inscription" method="post">

  Nom :
  <input type="text" name="nom" required>
  <br><br>

  Prénom :
  <input type="text" name="prenom" required>
  <br><br>

  Mot de passe :
  <input type="password" name="motDePasse" required>
  <br><br>

  <button type="submit">S'inscrire</button>

</form>

<br>
<a href="accueil">Retour à l'accueil</a>

</body>
</html>
