<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Message" %>

<html>
<head>
    <title>Accueil</title>
</head>

<body>

<h2>Messages Publics</h2>

<h3>Ajouter un message</h3>

<form action="message" method="post">

    Sujet :
    <input type="text" name="sujet" required><br><br>

    Message :
    <textarea name="contenu" required></textarea><br><br>

    <button type="submit">Envoyer</button>

</form>

<hr>

<%
    List<Message> messages =
            (List<Message>) request.getAttribute("messages");

    if(messages != null){
        for(Message m : messages){
%>

<h3><%= m.getSujet() %></h3>
<p><%= m.getContenu() %></p>
<hr>

<%
        }
    }
%>

</body>
</html>