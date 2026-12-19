package com.brayancampos.portfolio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.brayancampos.portfolio.service.TechnologyService;
import com.brayancampos.portfolio.service.ProjectService;

import org.springframework.ui.Model;

@Controller
public class HomeController {

    private final TechnologyService technologyService;
    private final ProjectService projectService;

    public HomeController(TechnologyService technologyService, ProjectService projectService) {
        this.technologyService = technologyService;
        this.projectService = projectService;
    }
    

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("technologies", technologyService.getTechnologies());

        model.addAttribute("categories", technologyService.getCategories());

        model.addAttribute("projects", projectService.getProjects());

        return "index";
    }


}
