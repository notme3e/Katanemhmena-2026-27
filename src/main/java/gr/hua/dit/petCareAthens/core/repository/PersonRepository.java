package gr.hua.dit.petCareAthens.core.repository;

import gr.hua.dit.petCareAthens.core.model.Person;
import gr.hua.dit.petCareAthens.core.model.PersonType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {

    List<Person> findAllByPersonType(PersonType type);

    Optional<Person> findByEmailIgnoreCase(final String email);

    Optional<Person> findFirstByOrderByCreatedAtDesc();

    boolean existsByEmailIgnoreCase(final String email);

    boolean existsByPhoneNumber(final String phoneNumber);

    boolean existsByPersonIdIgnoreCase(final String personId);
}
