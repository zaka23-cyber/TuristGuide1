package com.example.touristattraction.repository;

import com.example.touristattraction.model.TouristAttraction;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TouristRepository {

    // vores "mini-database"
    private List<TouristAttraction> attractions = new ArrayList<>();

    public TouristRepository() {
        // Tilføjer lidt testdata til listen
        attractions.add(new TouristAttraction("Den Lille Havfrue", "Københavns mest berømte statue"));
        attractions.add(new TouristAttraction("Tivoli", "En af verdens ældste forlystelsesparker"));
    }

    //create
    public void addAttraction(TouristAttraction attraction){
        attractions.add(attraction);
    }
    // read (Henter alle
    public List<TouristAttraction> getAttractions(){
        return attractions;
    }
    //READ HENT INDEX
    public TouristAttraction getAttraction(int index) {
        if (index >= 0 && index < attractions.size()) {
            return attractions.get(index);
        }
        return null;
    }
    // UPDATE (erstat én via index)
    public void updateAttraction(int index, TouristAttraction updatedAttraction) {
        if (index >= 0 && index < attractions.size()) {
            attractions.set(index, updatedAttraction);
        }
    }
    // DELETE (fjern én via index)
    public void deleteAttraction(int index) {
        if (index >= 0 && index < attractions.size()) {
            attractions.remove(index);
        }
    }
}
