<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="fr.urn.mastersime.banqueimages.model.Image" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Banque d'images</title>

    <style>
        .gallery {
            display: flex;
            flex-wrap: wrap;
            gap: 10px;
        }

        .gallery img {
            width: 180px;
            height: 150px;
            object-fit: cover;
        }
    </style>
</head>

<body>

    <h1>Banque d'images</h1>

    <h2>Galerie aléatoire</h2>

    <a href="${pageContext.request.contextPath}/?page=select">
    <button type="button">Personnalisé</button>
    </a>

    <div class="gallery">

        <%
            List<Image> images =
                (List<Image>) request.getAttribute("images");

            if (images != null) {

                for (Image image : images) {
        %>

            <img src="${pageContext.request.contextPath}/<%= image.getPath() %>"
                 alt="<%= image.getName() %>">

        <%
                }
            }
        %>

    </div>

</body>
</html>