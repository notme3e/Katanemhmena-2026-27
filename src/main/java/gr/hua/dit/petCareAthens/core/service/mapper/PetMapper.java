package gr.hua.dit.petCareAthens.core.service.mapper;

import gr.hua.dit.petCareAthens.core.model.Pet;
import gr.hua.dit.petCareAthens.core.service.model.PetView;
import org.springframework.stereotype.Component;

@Component
public class PetMapper {

    private final PersonMapper personMapper;
    public PetMapper(final PersonMapper personMapper){
        if(personMapper == null) throw new NullPointerException();
        this.personMapper = personMapper;
    }

    public PetView convertPetToPetView(final Pet pet){
        if(pet == null) return null;

        return new PetView(pet.getId(),
                pet.getPetId(),
                pet.getName(),
                pet.getAge(),
                pet.getPetType(),
                this.personMapper.convertPersonToPersonView(pet.getOwner())
        );

    }
}
