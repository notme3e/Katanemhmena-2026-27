package gr.hua.dit.petCareAthens.core.service;

import gr.hua.dit.petCareAthens.core.service.model.PersonView;

import java.util.List;

public interface PersonDataService {

    List<PersonView> getAllPeople();
    List<PersonView> getVets();
    List<PersonView> getOwners();

}
