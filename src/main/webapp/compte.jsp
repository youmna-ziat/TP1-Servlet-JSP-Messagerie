<%--
  Created by IntelliJ IDEA.
  User: LENOVO
  Date: 25/02/2026
  Time: 23:43
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Message" %>

<html>
<head>
    <title>Mon compte</title>
</head>
<body>

<h2>Mes messages personnels</h2>

<%
    List<Message> messages =
            (List<Message>) request.getAttribute("messages");

    if (messages != null && !messages.isEmpty()) {
        for (Message m : messages) {
%>

<h3><%= m.getSujet() %></h3>
<p><%= m.getContenu() %></p>
<hr>

<%
    }
} else {
%>
<p>Aucun message personnel.</p>
<%
    }
%>

<form action="deconnexion" method="post">
    <button type="submit">Déconnexion</button>
</form>

</body>
</html>
