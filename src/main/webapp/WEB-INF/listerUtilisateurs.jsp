<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Liste des utilisateurs</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="container">
    <h1>Liste des utilisateurs</h1>

    <a href="addUser" class="button">Ajouter un utilisateur</a>
    <a href="${pageContext.request.contextPath}/logout" class="button">Se déconnecter</a>

    <c:if test="${empty utilisateurs}">
        <p class="message error">Aucun utilisateur trouvé.</p>
    </c:if>

    <c:if test="${not empty utilisateurs}">
        <table>
            <tr>
                <th>ID</th>
                <th>Prénom</th>
                <th>Nom</th>
                <th>Login</th>
                <th>Actions</th>
            </tr>

            <c:forEach var="u" items="${utilisateurs}">
                <tr>
                    <td>${u.id}</td>
                    <td>${u.prenom}</td>
                    <td>${u.nom}</td>
                    <td>${u.login}</td>
                    <td class="actions">
                        <a class="button" href="EditUser?id=${u.id}">Modifier</a>
                        <a class="button delete"
                           href="DeleteUser?id=${u.id}"
                           onclick="return confirm('Supprimer cet utilisateur ?');">
                           Supprimer
                        </a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </c:if>
</div>

</body>
</html>
