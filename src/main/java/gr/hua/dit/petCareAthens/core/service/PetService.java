package gr.hua.dit.petCareAthens.core.service;

import gr.hua.dit.petCareAthens.core.service.model.PetRegistrationRequest;
import gr.hua.dit.petCareAthens.core.service.model.PetView;
import jakarta.validation.Valid;

public interface PetService {
    PetView createPet(@Valid final PetRegistrationRequest request);

}
