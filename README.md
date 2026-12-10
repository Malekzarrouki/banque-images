# Banque d'images

**Zarrouki Malek**

Ce projet a été réalisé en Jakarta EE avec Maven et GlassFish. Il permet d'afficher une galerie de 50 images choisies aléatoirement ou de personnaliser la galerie en choisissant une catégorie et un nombre d'images. J'ai utilisé une architecture MVC avec les classes Image, ImageCategory et ImageBank pour gérer les images, GalleryService pour les traitements et un FrontController avec deux commandes pour gérer les requêtes. Les pages JSP servent à afficher les images le formulaire et les erreurs. J'ai aussi utilisé CDI pour l'injection des dépendances.