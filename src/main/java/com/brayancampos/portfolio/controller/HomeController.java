package com.brayancampos.portfolio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.brayancampos.portfolio.service.TechnologyService;

import org.springframework.ui.Model;

@Controller
public class HomeController {

    private final TechnologyService technologyService;

    public HomeController(TechnologyService technologyService) {
        this.technologyService = technologyService;
    }
    

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("technologies", technologyService.getTechnologies());

        model.addAttribute("categorias", technologyService.getCategories());

        return "index";
    }


}
