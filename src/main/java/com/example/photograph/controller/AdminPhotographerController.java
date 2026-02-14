package com.example.photograph.controller;

import com.example.photograph.model.Photographer;
import com.example.photograph.model.Portfolio;
import com.example.photograph.model.Availability;
import com.example.photograph.service.PhotographerService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.example.photograph.repository.PortfolioRepository;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminPhotographerController {

    private final PhotographerService photographerService;
    private final PortfolioRepository portfolioRepository;
    
    public AdminPhotographerController(PhotographerService photographerService,
        PortfolioRepository portfolioRepository) {
        this.photographerService = photographerService;
        this.portfolioRepository = portfolioRepository;
    }

    // ================= Photographer CRUD =================

    // List all photographers
    @GetMapping("/photographers")
    public String listPhotographers(Model model) {
        List<Photographer> photographers = photographerService.getAllPhotographers();
        model.addAttribute("photographers", photographers);
        return "admin/photographers-list";
    }

    // Show add form
    @GetMapping("/photographer/add")
    public String addPhotographerForm(Model model) {
        model.addAttribute("photographer", new Photographer());
        return "admin/photographer-form";
    }

    // Show edit form
    @GetMapping("/photographer/edit/{id}")
    public String editPhotographerForm(@PathVariable Long id, Model model) {
        Photographer photographer = photographerService.getPhotographerById(id);
        model.addAttribute("photographer", photographer);
        return "admin/photographer-form";
    }

    // Save photographer (add/edit)
    @PostMapping("/photographer/save")
    public String savePhotographer(@ModelAttribute Photographer photographer) {
        photographerService.savePhotographer(photographer);
        return "redirect:/admin/photographers";
    }

    // Delete photographer


    // ================= Portfolio Management =================

    // Show portfolio page for a photographer
    @GetMapping("/photographer/{id}/portfolio")
    public String managePortfolio(@PathVariable Long id, Model model) {
        Photographer photographer = photographerService.getPhotographerById(id);
        List<Portfolio> portfolios = photographerService.getPortfolioByPhotographer(id);
        model.addAttribute("photographer", photographer);
        model.addAttribute("portfolios", portfolios);
        return "admin/portfolio-form";
    }

    


@PostMapping("/photographer/{id}/portfolio/upload")
public String uploadPortfolio(
        @PathVariable Long id,
        @RequestParam("portfolioFiles") MultipartFile[] files) {

    Photographer photographer = photographerService.getPhotographerById(id);

    String uploadDir = "C:/Hasini/portfolio/";

    for (MultipartFile file : files) {
        if (!file.isEmpty()) {
            try {
                String filename = System.currentTimeMillis() + "_" + file.getOriginalFilename();
                Path path = Paths.get(uploadDir + filename);

                Files.createDirectories(path.getParent());
                Files.write(path, file.getBytes());

                Portfolio portfolio = new Portfolio();
                portfolio.setPhotographer(photographer);
                portfolio.setImagePath("/uploads/" + filename);

                portfolioRepository.save(portfolio);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    return "redirect:/admin/photographer/edit/" + id;
}




    // ================= Availability Management =================

    // Show availability page for a photographer
    @GetMapping("/photographer/{id}/availability")
    public String manageAvailability(@PathVariable Long id, Model model) {
        Photographer photographer = photographerService.getPhotographerById(id);
        List<Availability> availabilities = photographerService.getAvailability(id);
        model.addAttribute("photographer", photographer);
        model.addAttribute("availabilities", availabilities);
        model.addAttribute("newAvailability", new Availability());
        return "admin/availability-form";
    }

    // Add new availability date
    @PostMapping("/photographer/{id}/availability/add")
    public String addAvailability(@PathVariable Long id,
                                  @ModelAttribute("newAvailability") Availability availability) {
        Photographer photographer = photographerService.getPhotographerById(id);
        availability.setPhotographer(photographer);
        photographerService.saveAvailability(availability);
        return "redirect:/admin/photographer/" + id + "/availability";
    }

    // Delete availability date
    @GetMapping("/photographer/{photographerId}/availability/delete/{availabilityId}")
    public String deleteAvailability(@PathVariable Long photographerId,
                                     @PathVariable Long availabilityId) {
        photographerService.deleteAvailability(availabilityId);
        return "redirect:/admin/photographer/" + photographerId + "/availability";
    }

    @PostMapping("/photographer/save")
    public String savePhotographer(@Valid @ModelAttribute Photographer photographer,
                                   BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "admin/photographer-form";
        }
        photographerService.savePhotographer(photographer);
        return "redirect:/admin/photographers";
    }

    // Soft delete
    @GetMapping("/photographer/delete/{id}")
    public String deletePhotographer(@PathVariable Long id) {
        photographerService.softDeletePhotographer(id); // call service method
        return "redirect:/admin/photographers";
    }

}
