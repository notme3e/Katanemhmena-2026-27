package gr.hua.dit.petCareAthens.core.service.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CompleteAppointmentRequest(@NotNull @Positive Long id,
                                         @NotNull @NotBlank @Size(max = 255) String reasonForAppointment,
                                         @NotNull @NotBlank @Size(max = 1000) String vetNotes) {
}
