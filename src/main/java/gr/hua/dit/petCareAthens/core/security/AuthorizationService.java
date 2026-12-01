package gr.hua.dit.petCareAthens.core.security;

import gr.hua.dit.petCareAthens.core.model.Appointment;
import gr.hua.dit.petCareAthens.core.model.Pet;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class AuthorizationService {

    private final CurrentUserProvider currentUserProvider;

    public AuthorizationService(final CurrentUserProvider currentUserProvider) {
        this.currentUserProvider = Objects.requireNonNull(currentUserProvider);
    }

    public void checkPetAccess(final Pet pet) {
        Objects.requireNonNull(pet, "pet must not be null");
        CurrentUser user = currentUserProvider.getCurrentUser()
                .orElseThrow(() -> new AccessDeniedException("Unauthenticated"));

        boolean isOwner = pet.getOwner() != null
                && pet.getOwner().getId() != null
                && pet.getOwner().getId().equals(user.id());

        if (!isOwner) {
            throw new AccessDeniedException("You do not own this pet");
        }
    }

    public void checkAppointmentAccess(final Appointment appointment) {
        Objects.requireNonNull(appointment, "appointment must not be null");
        CurrentUser user = currentUserProvider.getCurrentUser()
                .orElseThrow(() -> new AccessDeniedException("Unauthenticated"));

        boolean allowed = switch (user.type()) {
            case OWNER -> appointment.getOwner() != null
                    && appointment.getOwner().getId() != null
                    && appointment.getOwner().getId().equals(user.id());
            case VET -> appointment.getVet() != null
                    && appointment.getVet().getId() != null
                    && appointment.getVet().getId().equals(user.id());
        };

        if (!allowed) {
            throw new AccessDeniedException("You do not have access to this appointment");
        }
    }
}
