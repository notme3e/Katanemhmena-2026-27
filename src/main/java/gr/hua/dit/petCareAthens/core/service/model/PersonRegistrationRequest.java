package gr.hua.dit.petCareAthens.core.service.model;

import gr.hua.dit.petCareAthens.core.model.PersonType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PersonRegistrationRequest(@NotNull PersonType personType,
                                        @NotNull @NotBlank @Size(max = 20) String personId,
                                        @NotNull @NotBlank @Size(max = 100) String fullname,
                                        @NotNull @NotBlank @Size(max = 100) @Email String email,
                                        @NotNull @NotBlank @Size(max = 18) String phone,
                                        @NotNull @NotBlank @Size(min = 10, max = 24) String rawPassword) {
}
