package fr.urn.mastersime.banqueimages.model;

import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import java.io.File;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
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

    public List<Image> getRandomImagesByCategory(String categoryName, int number) {

    List<Image> images =
        new ArrayList<>(getImagesByCategory(categoryName));

    List<Image> selectedImages = new ArrayList<>();

    if (number <= 0 || number > images.size()) {
        return selectedImages;
    }

    Collections.shuffle(images);

    for (int i = 0; i < number; i++) {
        selectedImages.add(images.get(i));
    }

    return selectedImages;
    }

    public void loadImages(String directoryPath) {

    File directory = new File(directoryPath);
    File[] folders = directory.listFiles();
    if (folders != null) {
        for (File folder : folders) {
            if (folder.isDirectory()) {
                ImageCategory category =
                    new ImageCategory(folder.getName());
                File[] files = folder.listFiles();
                if (files != null) {
                    for (File file : files) {
                        if (file.isFile()) {
                            Image image = new Image(
                                file.getName(),
                                "images/" + folder.getName()
                                    + "/" + file.getName()
                            );
                            category.addImage(image);
                        }
                    }
                }
                this.addCategory(category);
            }
        }
    }
}
}