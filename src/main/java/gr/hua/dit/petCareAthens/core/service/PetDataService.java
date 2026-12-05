package gr.hua.dit.petCareAthens.core.service;

import gr.hua.dit.petCareAthens.core.model.PetType;
import gr.hua.dit.petCareAthens.core.service.model.PetView;

import java.util.List;
import java.util.Optional;

public interface PetDataService {

    List<PetView> getAllPets();
    Optional<PetView> getPetById(final Long id);
    Optional<PetView> getPetByPetId(final String petId);
    List<PetView> getPetsByOwnerId(final Long ownerId);
    List<PetView> getPetsByType(final PetType petType);
}
