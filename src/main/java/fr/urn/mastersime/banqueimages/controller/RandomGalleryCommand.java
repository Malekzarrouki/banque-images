package fr.urn.mastersime.banqueimages.controller;

import java.util.List;

import jakarta.enterprise.context.Dependent;
import jakarta.enterprise.inject.Typed;
import jakarta.inject.Inject;
import jakarta.servlet.http.HttpServletRequest;

import fr.urn.mastersime.banqueimages.model.Image;
import fr.urn.mastersime.banqueimages.service.GalleryService;

@Dependent
@Typed(RandomGalleryCommand.class)
public class RandomGalleryCommand extends Command {

    @Inject
    private GalleryService galleryService;

    @Override
    public String execute(HttpServletRequest request) {

        List<Image> images = galleryService.getRandomImages(50);

        request.setAttribute("images", images);

        return "/gallery.jsp";
    }
}