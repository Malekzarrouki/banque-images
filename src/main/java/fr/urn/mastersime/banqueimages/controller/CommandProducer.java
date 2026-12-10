package fr.urn.mastersime.banqueimages.controller;

import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import jakarta.servlet.http.HttpServletRequest;

@RequestScoped
public class CommandProducer {

    @Inject
    private HttpServletRequest request;
    @Inject
    private RandomGalleryCommand randomGalleryCommand;
    @Inject
    private CustomGalleryCommand customGalleryCommand;

    @Produces
    @RequestScoped
    public Command getCommand() {
        String page = request.getParameter("page");
        if ("select".equals(page) || "custom".equals(page)) {
            return customGalleryCommand;
        }
        return randomGalleryCommand;
    }
}