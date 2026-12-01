package fr.urn.mastersime.banqueimages.model;

import java.util.ArrayList;
import java.util.List;

public class ImageBank {

    private List<ImageCategory> categories;

    public ImageBank() {
        this.categories = new ArrayList<>();
    }

    public List<ImageCategory> getCategories() {
        return categories;
    }

    public void addCategory(ImageCategory category) {
        this.categories.add(category);
    }
}