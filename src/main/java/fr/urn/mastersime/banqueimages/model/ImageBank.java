package fr.urn.mastersime.banqueimages.model;

import java.util.Collections;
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

    public List<Image> getImagesByCategory(String categoryName) {

    for (ImageCategory category : categories) {

        if (category.getName().equals(categoryName)) {
            return category.getImages();
        }
    }

    return new ArrayList<>();
    }

    public List<Image> getRandomImages(int number) {

    List<Image> allImages = new ArrayList<>();

    for (ImageCategory category : categories) {

        for (Image image : category.getImages()) {
            allImages.add(image);
        }
    }

    Collections.shuffle(allImages);

    List<Image> selectedImages = new ArrayList<>();

    for (int i = 0; i < number && i < allImages.size(); i++) {
        selectedImages.add(allImages.get(i));
    }

    return selectedImages;
}
}