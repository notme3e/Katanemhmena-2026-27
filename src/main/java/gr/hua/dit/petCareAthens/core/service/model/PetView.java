package gr.hua.dit.petCareAthens.core.service.model;

import gr.hua.dit.petCareAthens.core.model.PetType;

public record PetView(long id,
                      String petId,
                      String name,
                      int age,
                      PetType petType,
                      PersonView owner) {
}
