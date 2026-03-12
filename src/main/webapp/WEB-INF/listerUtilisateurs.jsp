<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Liste des utilisateurs</title>
    <link rel="stylesheet" type="text/css" href="css/Style.css">
</head>

<body>

<header>Gestion des utilisateurs</header>

<nav>
    <ul>
        <li><a href="add">Ajouter</a></li>
        <li><a href="list">Lister</a></li>
        <li><a href="logout">Se déconnecter</a></li>
        
    </ul>
</nav>

<section class="liste">
    <h1 id="titre-principal">Liste des utilisateurs</h1>

    <c:choose>

        <c:when test="${empty utilisateurs}">
            <p>Désolé, la liste des utilisateurs est vide</p>
        </c:when>

        <c:otherwise>

            <table>
                <tr>
                    <th>ID</th>
                    <th>Nom</th>
                    <th>Prénom</th>
                    <th>Login</th>
                    <th>Password</th>
                    <th colspan="2">Actions</th>
                </tr>

                <c:forEach var="utilisateur" items="${utilisateurs}">
                    <tr>
                        <td>${utilisateur.id}</td>
                        <td>${utilisateur.nom}</td>
                        <td>${utilisateur.prenom}</td>
                        <td>${utilisateur.login}</td>
                        <td>${utilisateur.password}</td>

                        <td>
                            <a href="edit?id=${utilisateur.id}">Modifier</a>
                        </td>

                        <td>
                            <a href="delete?id=${utilisateur.id}"
                               onclick="return confirm('En êtes vous sûr ?')">
                               Supprimer
                            </a>
                        </td>
                    </tr>
                </c:forEach>

            </table>

        </c:otherwise>

    </c:choose>
</section>

<footer>M2GLs &copy; Décembre 2025</footer>

</body>
</html>
