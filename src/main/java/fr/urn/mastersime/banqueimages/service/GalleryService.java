package fr.urn.mastersime.banqueimages.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import fr.urn.mastersime.banqueimages.model.Image;
import fr.urn.mastersime.banqueimages.model.ImageBank;

@ApplicationScoped
public class GalleryService {
    @Inject
    private ImageBank imageBank;
    public List<Image> getRandomImages(int number) {
        return imageBank.getRandomImages(number);
    }
    public List<Image> getRandomImagesByCategory(String categoryName, int number) {
    return imageBank.getRandomImagesByCategory(categoryName, number);
    }
    public void loadImages(String directoryPath) {
    imageBank.loadImages(directoryPath);
    }
}