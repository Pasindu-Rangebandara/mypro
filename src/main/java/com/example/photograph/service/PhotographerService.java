package com.example.photograph.service;

import com.example.photograph.model.Photographer;
import com.example.photograph.model.Portfolio;
import com.example.photograph.model.Availability;
import com.example.photograph.repository.PhotographerRepository;
import com.example.photograph.repository.PortfolioRepository;
import com.example.photograph.repository.AvailabilityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PhotographerService {

    @Autowired
    private PhotographerRepository photographerRepository;

    @Autowired
    private PortfolioRepository portfolioRepository;

    @Autowired
    private AvailabilityRepository availabilityRepository;

    // ===== Public & Admin =====

    // Get single photographer by ID
    public Photographer getPhotographerById(Long id) {
        return photographerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Photographer not found"));
    }

    // Get all photographers (for admin list or public listing)
    public List<Photographer> getAllPhotographers() {
        return photographerRepository.findAll();
    }

    // Save or update photographer (admin)
    public Photographer savePhotographer(Photographer photographer) {
        return photographerRepository.save(photographer);
    }

    // Delete photographer (admin)
    public void deletePhotographer(Long id) {
        photographerRepository.deleteById(id);
    }

    // ===== Portfolio Methods =====

    public List<Portfolio> getPortfolioByPhotographer(Long id) {
        return portfolioRepository.findByPhotographer_Id(id);
    }

    public Portfolio savePortfolio(Portfolio portfolio) {
        return portfolioRepository.save(portfolio);
    }
    

    // ===== Availability Methods =====

    public List<String> getAvailableDates(Long id) {
        List<Availability> availabilities = availabilityRepository.findByPhotographer_Id(id);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return availabilities.stream()
                .map(a -> a.getDate().format(formatter))
                .collect(Collectors.toList());
    }

    public List<Availability> getAvailability(Long id) {
        return availabilityRepository.findByPhotographer_Id(id);
    }

    public Availability saveAvailability(Availability availability) {
        return availabilityRepository.save(availability);
    }

    public void deleteAvailability(Long id) {
    availabilityRepository.deleteById(id);
}

    // Soft delete a photographer
    public void softDeletePhotographer(Long id) {
        Photographer p = getPhotographerById(id); // reuse your existing getPhotographerById
        p.setDeleted(true);
        photographerRepository.save(p);
    }

    // Optional: only return non-deleted photographers
    public List<Photographer> getAllActivePhotographers() {
        return photographerRepository.findAll()
                .stream()
                .filter(p -> !p.isDeleted())
                .collect(Collectors.toList());
    }


}
