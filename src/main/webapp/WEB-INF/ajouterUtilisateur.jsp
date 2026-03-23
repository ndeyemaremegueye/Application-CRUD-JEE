<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Ajouter un utilisateur</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="container">
    <h1>Ajouter un utilisateur</h1>

    <form method="post" action="addUser">

        <label>Prénom</label>
        <input type="text" name="prenom" value="${form.prenom}">
        <span class="error">${form.erreurs.prenom}</span><br>

        <label>Nom</label>
        <input type="text" name="nom" value="${form.nom}">
        <span class="error">${form.erreurs.nom}</span><br>

        <label>Login</label>
        <input type="text" name="login" value="${form.login}">
        <span class="error">${form.erreurs.login}</span><br>

        <label>Mot de passe</label>
        <input type="password" name="password">
        <span class="error">${form.erreurs.password}</span><br>

        <label>Confirmation mot de passe</label>
        <input type="password" name="passwordConfirm">x
        <span class="error">${form.erreurs.passwordConfirm}</span><br>

        <input type="submit" value="Ajouter">

    </form>

    <br>
    <a href="listUser" class="button">Retour à la liste</a>
</div>

</body>
</html>
