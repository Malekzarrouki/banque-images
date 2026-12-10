<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Galerie personnalisée</title>
</head>
<body>
    <h1>Galerie personnalisée</h1>
    <form action="${pageContext.request.contextPath}/" method="get">
        <input type="hidden" name="page" value="custom">
        <p>Catégorie :</p>
        <input type="text" name="category" required>
        <p>Nombre d'images :</p>
        <input type="number" name="number" min="1" required>
        <br><br>
        <button type="submit">Afficher les images</button>
    </form>
    <br>
    <a href="${pageContext.request.contextPath}/">Retour</a>
</body>
</html>