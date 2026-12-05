package gr.hua.dit.petCareAthens.core.service.mapper;

import gr.hua.dit.petCareAthens.core.model.Person;
import gr.hua.dit.petCareAthens.core.service.model.PersonView;
import org.springframework.stereotype.Component;

@Component
public class PersonMapper {

    public PersonView convertPersonToPersonView(final Person person){
        if(person == null) return null;
        final  PersonView personView = new PersonView(person.getId(),
                person.getPersonId(),
                person.getFullname(),
                person.getPhone(),
                person.getEmail(),
                person.getPersonType());
        return personView;
    }
}
