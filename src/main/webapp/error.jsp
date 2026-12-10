<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Erreur</title>
</head>
<body>
    <h1>Erreur</h1>
    <p>${requestScope.error}</p>
    <a href="${pageContext.request.contextPath}/?page=select">Retour</a>
</body>
</html>