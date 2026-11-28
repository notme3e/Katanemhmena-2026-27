package gr.hua.dit.petCareAthens.core.repository;

import gr.hua.dit.petCareAthens.core.model.Appointment;
import gr.hua.dit.petCareAthens.core.model.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.Collection;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findAllByOwnerId(Long ownerId);

    List<Appointment> findAllByVetId(Long vetId);

    List<Appointment> findAllByPetId(Long petId);

    List<Appointment> findByStatusAndQueuedAtBefore(final AppointmentStatus status, Instant before);

    //TODO not ideal, might change it to: existsOverlappingAppointment
    boolean existsByOwnerIdAndVetIdAndPetIdAndStatusIn(final Long ownerId, final Long vetId, final Long petId, final Collection<AppointmentStatus> statuses);
}
