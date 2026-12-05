package gr.hua.dit.petCareAthens.core.service;

import gr.hua.dit.petCareAthens.core.repository.AppointmentRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.ZoneId;

@Service
public class AppointmentReminderService {
    private static final ZoneId ATHENS = ZoneId.of("Europe/Athens");
    private final AppointmentRepository appointments;
    private final AppointmentReminderDelivery delivery;

    public AppointmentReminderService(AppointmentRepository appointments, AppointmentReminderDelivery delivery){
        this.appointments = appointments;
        this.delivery = delivery;
    }

    //@Scheduled the day before the appointmnt
}
