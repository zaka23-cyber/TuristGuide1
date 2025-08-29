package com.example.touristattraction.service;

import com.example.touristattraction.model.TouristAttraction;
import com.example.touristattraction.repository.TouristRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TouristService {

    private final TouristRepository touristRepository;

    // constructor injection
    public TouristService(TouristRepository touristRepository) {
        this.touristRepository = touristRepository;
    }

    // CREATE
    public void addAttraction(TouristAttraction attraction) {
        touristRepository.addAttraction(attraction);
    }
    // læser alle
    public List<TouristAttraction> getAllAttractions(){
        return touristRepository.getAttractions();
    }
    public TouristAttraction getAttraction(int index) {
        return touristRepository.getAttraction(index);
    }
    // UPDATE
    public void updateAttraction(int index, TouristAttraction updatedAttraction) {
        touristRepository.updateAttraction(index, updatedAttraction);
    }
    // DELETE
    public void deleteAttraction(int index) {
        touristRepository.deleteAttraction(index);
    }
}
