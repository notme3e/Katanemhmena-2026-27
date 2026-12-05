package gr.hua.dit.petCareAthens.core.service;

import gr.hua.dit.petCareAthens.core.service.model.AppointmentView;
import gr.hua.dit.petCareAthens.core.service.model.CompleteAppointmentRequest;
import gr.hua.dit.petCareAthens.core.service.model.OpenAppointmentRequest;
import gr.hua.dit.petCareAthens.core.service.model.StartAppointmentRequest;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Optional;

public interface AppointmentService {
    Optional<AppointmentView> getAppointment(final Long id);
    List<AppointmentView> getAppointments();
    AppointmentView openAppointment(@Valid final OpenAppointmentRequest openAppointmentRequest, final boolean notify);
    AppointmentView openAppointment(@Valid final OpenAppointmentRequest openAppointmentRequest);
    AppointmentView startAppointment(@Valid final StartAppointmentRequest startAppointmentRequest);
    AppointmentView completeAppointment(@Valid final CompleteAppointmentRequest completeAppointmentRequest);

}
