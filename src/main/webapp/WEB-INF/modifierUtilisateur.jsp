<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
    <title>Modification d'un utilisateur</title>
    <link rel="stylesheet" type="text/css" href="css/Style.css">
</head>
<body>

<header>Gestion des utilisateurs</header>

<nav>
    <ul>
        <li><a href="add">Ajouter</a></li>
        <li><a href="list">Lister</a></li>
    </ul>
</nav>

<section>
    <h1 id="titre-principal">Modification d'un utilisateur</h1>

    <form class="main" method="post" action="edit">

        <!-- ID caché -->
        <input type="hidden" name="id" value="${ user.id }">

        <div class="formItem">
            <label>Prénom</label>
            <input type="text" name="prenom" value="${ user.prenom }" required>
        </div>

        <div class="formItem">
            <label>Nom</label>
            <input type="text" name="nom" value="${ user.nom }" required>
        </div>

        <div class="formItem">
            <label>Login</label>
            <input type="text" name="login" value="${ user.login }" required>
        </div>
        
        <div class="formItem">
            <label>Password</label>
            <input type="password" name="password" value="${ user.password }" required>
        </div>

       

        <div class="formItem">
            <input type="submit" value="Modifier">
        </div>

    </form>
</section>

</body>
</html>