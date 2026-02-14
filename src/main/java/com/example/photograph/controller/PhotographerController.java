package com.example.photograph.controller;

import com.example.photograph.model.Photographer;
import com.example.photograph.model.Portfolio;
import com.example.photograph.repository.PhotographerRepository;
import com.example.photograph.service.PhotographerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class PhotographerController {

    @Autowired
    private PhotographerService photographerService;
    private final PhotographerRepository photographerRepository;

    public PhotographerController(PhotographerRepository photographerRepository) {
        this.photographerRepository = photographerRepository;
    }

    @GetMapping("/photographer/{id}")
    public String viewPhotographer(@PathVariable Long id, Model model) {
        Photographer photographer = photographerService.getPhotographerById(id);
        List<Portfolio> portfolios = photographerService.getPortfolioByPhotographer(id);
        List<String> availableDates = photographerService.getAvailableDates(id);

        model.addAttribute("photographer", photographer);
        model.addAttribute("portfolios", portfolios);
        model.addAttribute("availableDates", availableDates);

        return "photographerprofiles"; // Thymeleaf template
    }

    @GetMapping("/photographers")
    public String listPhotographers(@RequestParam(defaultValue = "0") int page,
                                    @RequestParam(defaultValue = "name") String sortBy,
                                    Model model) {
        Pageable pageable = PageRequest.of(page, 5, Sort.by(sortBy));
        Page<Photographer> photographersPage = photographerRepository.findAll(pageable);
        model.addAttribute("photographersPage", photographersPage);
        return "admin/photographers-list";
    }

}
