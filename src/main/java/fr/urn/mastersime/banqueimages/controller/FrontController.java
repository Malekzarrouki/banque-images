package fr.urn.mastersime.banqueimages.controller;

import java.io.IOException;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import fr.urn.mastersime.banqueimages.service.GalleryService;

@WebServlet("")
public class FrontController extends HttpServlet {

    @Inject
    private GalleryService galleryService;

    @Inject
    private RandomGalleryCommand randomGalleryCommand;

    @Override
    public void init() throws ServletException {
        String directoryPath =
            getServletContext().getRealPath("/images");
        if (directoryPath == null) {
            throw new ServletException("Dossier des images introuvable");
        }
        galleryService.loadImages(directoryPath);
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        String page = randomGalleryCommand.execute(request);
        request.getRequestDispatcher(page).forward(request, response);
    }
}