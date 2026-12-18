package com.brayancampos.portfolio.model;

public class Technology {
    private String name;
    private String icon;
    private String category;
    private String description;
    private boolean featured;
    

    public Technology(String name, String icon, String category, String description, boolean featured) {
        this.name = name;
        this.icon = icon;
        this.category = category;
        this.description = description;
        this.featured = featured;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isFeatured() {
        return featured;
    }

    public void setFeatured(boolean featured) {
        this.featured = featured;
    }
}
