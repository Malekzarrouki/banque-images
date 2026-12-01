package fr.urn.mastersime.banqueimages.controller;

import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;

@RequestScoped
public class CommandProducer {

    @Inject
    private RandomGalleryCommand randomGalleryCommand;

    @Produces
    @RequestScoped
    public Command getCommand() {
        return randomGalleryCommand;
    }
}