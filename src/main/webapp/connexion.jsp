<%--
  Created by IntelliJ IDEA.
  User: LENOVO
  Date: 25/02/2026
  Time: 23:15
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Connexion</title>
</head>
<body>

<h2>Connexion</h2>

<form action="connexion" method="post">

    <input type="text" name="nom"
           placeholder="Nom" required><br><br>

    <input type="text" name="prenom"
           placeholder="Prénom" required><br><br>

    <input type="password" name="motDePasse"
           placeholder="Mot de passe" required><br><br>

    <button type="submit">Se connecter</button>

</form>

</body>
</html>