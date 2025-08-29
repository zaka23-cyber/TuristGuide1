package com.example.touristattraction.controller;

import com.example.touristattraction.model.TouristAttraction;
import com.example.touristattraction.service.TouristService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("attractions")
public class TouristController {

    private final TouristService touristService;

    public TouristController(TouristService touristService) {
        this.touristService = touristService;
    }

    // READ: hent alle attraktioner
    @GetMapping
    public ResponseEntity<List<TouristAttraction>> getAllAttractions() {
        return ResponseEntity.ok(touristService.getAllAttractions());
    }

    // READ: hent én attraktion ud fra index
    @GetMapping("/{index}")
    public ResponseEntity<TouristAttraction> getAttraction(@PathVariable int index) {
        TouristAttraction attraction = touristService.getAttraction(index);
        if (attraction != null) {
            return ResponseEntity.ok(attraction);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // CREATE: tilføj ny attraktion
    @PostMapping("/add")
    public ResponseEntity<String> addAttraction(@RequestBody TouristAttraction attraction) {
        touristService.addAttraction(attraction);
        return ResponseEntity.ok("Attraction added!");
    }

    // UPDATE: opdater attraktion ved index
    @PostMapping("/update/{index}")
    public ResponseEntity<String> updateAttraction(@PathVariable int index,
                                                   @RequestBody TouristAttraction updated) {
        touristService.updateAttraction(index, updated);
        return ResponseEntity.ok("Attraction updated!");
    }

    // DELETE: slet attraktion ved index
    @PostMapping("/delete/{index}")
    public ResponseEntity<String> deleteAttraction(@PathVariable int index) {
        touristService.deleteAttraction(index);
        return ResponseEntity.ok("Attraction deleted!");
    }
}
