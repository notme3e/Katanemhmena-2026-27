package gr.hua.dit.petCareAthens.core.repository;

import gr.hua.dit.petCareAthens.core.model.Pet;
import gr.hua.dit.petCareAthens.core.model.PetType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PetRepository extends JpaRepository<Pet, Long> {

    List<Pet> findAllByPetType(PetType petType);

    List<Pet> findAllByOwner_Id(Long ownerId);

    boolean existsByPetIdIgnoreCase(final String petId);
}
