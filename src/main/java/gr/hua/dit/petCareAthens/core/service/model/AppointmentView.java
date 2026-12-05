package gr.hua.dit.petCareAthens.core.service.model;

import gr.hua.dit.petCareAthens.core.model.AppointmentStatus;

import java.time.Instant;

public record AppointmentView(long id,
                              PersonView owner,
                              PersonView vet,
                              PetView pet,
                              Instant date,
                              AppointmentStatus status,
                              String reasonForAppointment,
                              String vetNotes,
                              Instant queuedAt,
                              Instant completedAt) {
}
