<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>${ isAddForm ? 'Ajout' : 'Modification'} d'un utilisateur</title>
    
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

	<c:if test="${ !empty message  }" >
		<div class="alert alert-danger">
			<c:out value="${ message }"/>
		</div>
	</c:if>

    <!-- Titre principal (important pour le CSS) -->
    <h1 id="titre-principal">${ isAddForm  ? 'Ajout' : 'Modification'} d'un utilisateur</h1>

    <form class="main" method="post" action="${isAddForm ? 'add' : 'edit' }">
	    <c:if test="${ !isAddForm }">
	    	<input type="hidden" name="id" value="${ form.id }">
		</c:if>
    
    

        <div class="formItem">
            <label for="prenom">Prénom</label>
            <input type="text" id="prenom" name="prenom" value="${ form.prenom }">
            <c:if test="${ !empty errors.prenom }">
            	<span class="error">${ errors.prenom }</span>
        	</c:if>
        </div>

        <div class="formItem">
            <label for="nom">Nom</label>
            <input type="text" id="nom" name="nom" value="${ form.nom }">
			<c:if test="${ !empty errors.nom }">
            <span class="error">${ errors.nom }</span>
        </c:if>            
        </div>

        <div class="formItem">
            <label for="login">Login</label>
            <input type="text" id="login" name="login" value="${ form.login }">
        	<c:if test="${ !empty errors.login }">
            	<span class="error">${ errors.login }</span>
        	</c:if>
        </div>
        <div class="formItem">
		    <label for="password">Mot de passe</label>
		    <input type="password" id="password" name="password" value="${ form.password }">
		    <c:if test="${ !empty errors.password }">
		        <span class="error">${ errors.password }</span>
		    </c:if>
		</div>
		
		
		<c:if test="${isAddForm }">
			<div class="formItem">
			    <label for="passwordBis">Mot de passe (confirmation)</label> <input type="password" id="passwordBis" name="passwordBis" value="${ form.passwordBis }">
			    <c:if test="${ !empty errors.passwordBis }">
			        <span class="error">${ errors.passwordBis }</span> </c:if>
			</div>
		
		</c:if>
		

        <div class="formItem">
            <input type="submit" value="${isAddForm ? 'Ajouter' : 'Modifier' }">
        </div>

    </form>

</section>

<footer>M2GLs &copy; Décembre 2025</footer>

</body>
</html>
