package gr.hua.dit.petCareAthens.core.service.mapper;

import gr.hua.dit.petCareAthens.core.model.Appointment;
import gr.hua.dit.petCareAthens.core.service.model.AppointmentView;
import org.springframework.stereotype.Component;

@Component
public class AppointmentMapper {

    private final PersonMapper personMapper;
    private final PetMapper petMapper;

    public AppointmentMapper(final PersonMapper personMapper, PetMapper petMapper){
        if(personMapper == null || petMapper == null) throw new NullPointerException();
        this.personMapper = personMapper;
        this.petMapper = petMapper;
    }

    public AppointmentView convertAppointmentToAppointmentView(final Appointment appointment){
        if(appointment == null) return null;
        return new AppointmentView(appointment.getId(),
                this.personMapper.convertPersonToPersonView(appointment.getOwner()),
                this.personMapper.convertPersonToPersonView(appointment.getVet()),
                this.petMapper.convertPetToPetView(appointment.getPet()),
                appointment.getDate(),
                appointment.getStatus(),
                appointment.getReasonForAppointment(),
                appointment.getVetNotes(),
                appointment.getQueuedAt(),
                appointment.getCompletedAt()
        );
    }
}
