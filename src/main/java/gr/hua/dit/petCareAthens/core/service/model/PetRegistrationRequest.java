package gr.hua.dit.petCareAthens.core.service.model;

import gr.hua.dit.petCareAthens.core.model.PetType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PetRegistrationRequest(@NotBlank @Size(max = 20) String petId,
                                     @NotBlank @Size(max = 100) String name,
                                     @NotNull PetType petType,
                                     @Min(0) int age,
                                     @NotNull Long ownerId) {

}
