<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Connexion</title>
<link rel="stylesheet" type="text/css" href="css/Style.css">
</head>
<body>

<section>
        <h1>Connexion</h1>
        <c:if test="${!empty error}">
            <p style="color:red">${error}</p>
        </c:if>
        <form action="login" method="post" class="main">
            <div class="formItem">
                <label>Login :</label>
                <input type="text" name="login" required>
            </div>
            <div class="formItem">
                <label>Mot de passe :</label>
                <input type="password" name="password" required>
            </div>
            <div class="formItem">
                <input type="submit" value="Se connecter">
            </div>
        </form>
    </section>
</body>
</html>