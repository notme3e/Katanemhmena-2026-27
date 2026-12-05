package gr.hua.dit.petCareAthens.core.service.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record OpenAppointmentRequest(@NotNull @Positive Long ownerId,
                                     @NotNull @Positive Long vetId,
                                     @NotNull @Positive Long petId,
                                     @NotNull @NotBlank @Size(max = 255) String reasonForAppointment) {
}
