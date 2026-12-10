package fr.urn.mastersime.banqueimages.controller;
import java.util.List;
import jakarta.enterprise.context.Dependent;
import jakarta.enterprise.inject.Typed;
import jakarta.inject.Inject;
import jakarta.servlet.http.HttpServletRequest;
import fr.urn.mastersime.banqueimages.model.Image;
import fr.urn.mastersime.banqueimages.service.GalleryService;

@Dependent
@Typed(CustomGalleryCommand.class)
public class CustomGalleryCommand extends Command {
    @Inject
    private GalleryService galleryService;

    @Override
    public String execute(HttpServletRequest request) {
        String page = request.getParameter("page");
        if ("select".equals(page)) {
            return "/custom.jsp";
        }
        String category = request.getParameter("category");
        String numberText = request.getParameter("number");
        if (category == null || category.isEmpty() || numberText == null || numberText.isEmpty()) {
            request.setAttribute("error", "Veuillez remplir tous les champs.");
            return "/error.jsp";
        }
        try {
            int number = Integer.parseInt(numberText);
            List<Image> images = galleryService.getRandomImagesByCategory(category, number);
            if (images.isEmpty()) {
                request.setAttribute("error", "Categorie inexistante ou nombre d'images incorrect.");
                return "/error.jsp";
            }
            request.setAttribute("images", images);
            return "/gallery.jsp";
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Le nombre doit etre un entier.");
            return "/error.jsp";
        }
    }
}