package com.brayancampos.portfolio.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.brayancampos.portfolio.model.Technology;

@Service
public class TechnologyService {
    

    public List<Technology> getTechnologies() {
         List<Technology> technologies = new ArrayList<>();

         technologies.add(new Technology(
    "Java",
    "devicon-java-plain",
    "Backend",
    "Desenvolvimento de aplicações robustas e orientadas a objetos.",
    true
));

technologies.add(new Technology(
    "Python",
    "devicon-python-plain",
    "Backend",
    "Desenvolvimento de APIs, automações e inteligência artificial.",
    true
));

technologies.add(new Technology(
    "Spring Boot",
    "devicon-spring-plain",
    "Backend",
    "Construção de APIs REST e aplicações web em Java.",
    true
));

technologies.add(new Technology(
    "FastAPI",
    "devicon-fastapi-plain",
    "Backend",
    "Desenvolvimento de APIs assíncronas e integração com serviços de IA.",
    true
));

technologies.add(new Technology(
    "HTML5",
    "devicon-html5-plain",
    "Frontend",
    "Estruturação semântica de páginas web.",
    false
));

technologies.add(new Technology(
    "CSS3",
    "devicon-css3-plain",
    "Frontend",
    "Criação de interfaces responsivas e animações.",
    false
));

technologies.add(new Technology(
    "JavaScript",
    "devicon-javascript-plain",
    "Frontend",
    "Desenvolvimento de interfaces interativas e manipulação do DOM.",
    true
));

technologies.add(new Technology(
    "React",
    "devicon-react-original",
    "Frontend",
    "Construção de interfaces componentizadas e aplicações web.",
    false
));


technologies.add(new Technology(
    "MySQL",
    "devicon-mysql-original",
    "Database",
    "Modelagem, gerenciamento e consultas em bancos de dados relacionais.",
    true
));

technologies.add(new Technology(
    "Git",
    "devicon-git-plain",
    "Tools",
    "Controle de versão e gerenciamento de branches.",
    false
));

technologies.add(new Technology(
    "GitHub",
    "devicon-github-original",
    "Tools",
    "Hospedagem de repositórios e desenvolvimento colaborativo.",
    false
));

technologies.add(new Technology(
    "Docker",
    "devicon-docker-plain",
    "Tools",
    "Containerização de aplicações e configuração de ambientes.",
    true
));

technologies.add(new Technology(
    "Linux",
    "devicon-linux-plain",
    "Tools",
    "Ambientes de desenvolvimento e administração de servidores.",
    false
));

System.out.println("Total de tecnologias: " + technologies.size());

         return technologies;
    }


public List<String> getCategories() {
    return getTechnologies().stream().map(Technology::getCategory).distinct().toList();
}

}
