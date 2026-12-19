package com.brayancampos.portfolio.model;

import com.brayancampos.portfolio.enums.ProjectStatus;
import java.util.List;

public class Project {
    
    private Long id;
    private String name;
    private String description;
    private String image;
    private String githubUrl;
    private String demoUrl;
    private ProjectStatus status;
    private List<Technology> technologies;
    private boolean featured;


    public Project(Long id, String name, String description, String image, String githubUrl, String demoUrl, ProjectStatus status, List<Technology> technologies, boolean featured) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.image = image;
        this.githubUrl = githubUrl;
        this.demoUrl = demoUrl;
        this.status = status;
        this.technologies = technologies;
        this.featured = featured;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getGithubUrl() {
        return githubUrl;
    }

    public void setGithubUrl(String githubUrl) {
        this.githubUrl = githubUrl;
    }

    public String getDemoUrl() {
        return demoUrl;
    }

    public void setDemoUrl(String demoUrl) {
        this.demoUrl = demoUrl;
    }

    public ProjectStatus getStatus() {
        return status;
    }

    public void setStatus(ProjectStatus status) {
        this.status = status;
    }

    public List<Technology> getTechnologies() {
        return technologies;
    }

    public void setTechnologies(List<Technology> technologies) {
        this.technologies = technologies;
    }

    public boolean isFeatured() {
        return featured;
    }

    public void setFeatured(boolean featured) {
        this.featured = featured;
    }
}
