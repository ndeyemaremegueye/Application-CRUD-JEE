<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Modifier un utilisateur</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="container">
    <h1>Modifier un utilisateur</h1>

    <c:if test="${empty utilisateur}">
        <p class="message error">Utilisateur introuvable.</p>
    </c:if>

    <c:if test="${not empty utilisateur}">
        <form method="post" action="EditUser">

            <input type="hidden" name="id" value="${utilisateur.id}">

            <label>Prénom</label>
            <input type="text" name="prenom" value="${utilisateur.prenom}" required>

            <label>Nom</label>
            <input type="text" name="nom" value="${utilisateur.nom}" required>

            <label>Login</label>
            <input type="text" name="login" value="${utilisateur.login}" required>

            <label>Password</label>
            <input type="password" name="password" value="${utilisateur.password}" required>

            <input type="submit" value="Modifier">
        </form>
    </c:if>

    <br>
    <a href="listUser" class="button">Retour à la liste</a>
</div>

</body>
</html>
