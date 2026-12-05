package gr.hua.dit.petCareAthens.core.service;

import gr.hua.dit.petCareAthens.core.service.model.PersonRegistrationRequest;
import gr.hua.dit.petCareAthens.core.service.model.PersonRegistrationResult;

public interface PersonRegistrationService {

    PersonRegistrationResult register(final PersonRegistrationRequest request, final boolean notify);

    default PersonRegistrationResult register(final PersonRegistrationRequest request){
        return this.register(request, true);
    }

}
