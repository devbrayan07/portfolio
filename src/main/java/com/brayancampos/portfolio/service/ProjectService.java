package com.brayancampos.portfolio.service;

import org.springframework.stereotype.Service;
import com.brayancampos.portfolio.enums.ProjectStatus;
import com.brayancampos.portfolio.model.Project;
import com.brayancampos.portfolio.model.Technology;

import java.util.ArrayList;
import java.util.List;


@Service
public class ProjectService {
    private final TechnologyService technologyService;
    
    public ProjectService(TechnologyService technologyService) {
        this.technologyService = technologyService;
    }

    public List<Project> getProjects() {
        List<Project> projects = new ArrayList<>();

        List<Technology> technologies = technologyService.getTechnologies();

        List<Technology> araTechnologies = getTechnologiesByNames(technologies, List.of("Python", "FastAPI", "MySQL", "React", "Docker"));

        List<Technology> genesisTechnologies = getTechnologiesByNames(technologies, List.of("Python", "PyTorch", "Transformers", "Hugging Face", "Docker"));

        List<Technology> fablabTechnologies = getTechnologiesByNames(technologies, List.of("Java", "JavaFX", "MySQL", "Maven", "Git"));

        List<Technology> mercuryTechnologies = getTechnologiesByNames(technologies, List.of("Java", "Spring Boot", "MySQL", "Maven", "Git"));

        List<Technology> ivigTechnologies = getTechnologiesByNames(technologies, List.of("Java", "Spring Boot", "MySQL", "Maven", "Git"));

        List<Technology> portfolioTechnologies = getTechnologiesByNames(technologies, List.of("Java", "Spring Boot", "Thymeleaf", "Maven", "Git", "HTML5", "CSS3", "JavaScript"));



        projects.add(new Project(1L, 
            "A.R.A", 
            "Assistente de Raciocínio Adaptativo", 
            "/images/projects/ara-logo.svg", 
            null, 
            null, 
            ProjectStatus.IN_DEVELOPMENT, 
            araTechnologies, 
            true));

        projects.add(new Project(
            2L,
            "GENESIS", 
            "Modelo de linguagem próprio para a A.R.A", 
            null, 
            null, 
            null, 
            ProjectStatus.IN_DEVELOPMENT, 
            genesisTechnologies, 
            true));
        
        projects.add(new Project(
            3L,
            "FabLab FIRJAN SENAI", 
            "Sistema desktop desenvolvido para gerenciamento de recursos de um laboratório de fabricação digital", 
            null, 
            null, 
            null, 
            ProjectStatus.COMPLETED, 
            fablabTechnologies, 
            true));

        projects.add(new Project(
            4L, 
            "Consultoria Mercury", 
            "Aplicação Web para gestão de processos de consultoria", 
            null, 
            null, 
            null, 
            ProjectStatus.COMPLETED, 
            mercuryTechnologies, 
            true));

        
        projects.add(new Project(
            5L, 
            "IVIG Patrimônio", 
            "Sistema de gestão patrimonial para auxiliar no controle de bens e equipamentos institucionais", 
            null, 
            null, 
            null, 
            ProjectStatus.COMPLETED, 
            ivigTechnologies, 
            true));
        
        projects.add(new Project(
            5L, 
            "IVIG Estoque", 
            "Sistema de controle de estoque desenvolvido para organizar materiais e movimentações internas", 
            null, 
            null, 
            null, 
            ProjectStatus.COMPLETED, 
            ivigTechnologies, 
            false));
        
        projects.add(new Project(
            6L, 
            "Portfólio Pessoal", 
            "Portfólio pessoal desenvolvido para apresentar projetos e experiências profissionais", 
            null, 
            "https://github.com/devbrayan07/portfolio", 
            null, 
            ProjectStatus.COMPLETED, 
            portfolioTechnologies, 
            true));

        return projects;
    }

    private List<Technology> getTechnologiesByNames(List<Technology> technologies, List<String> names) {

        return technologies.stream().filter(technology -> names.contains(technology.getName())).toList();
    }
}
