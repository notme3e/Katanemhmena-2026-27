package gr.hua.dit.petCareAthens.core.security;

import gr.hua.dit.petCareAthens.core.model.Person;
import gr.hua.dit.petCareAthens.core.repository.PersonRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class ApplicationUserDetailsService implements UserDetailsService {

    private final PersonRepository personRepository;

    public ApplicationUserDetailsService(final PersonRepository personRepository) {
        this.personRepository = Objects.requireNonNull(personRepository);
    }

    @Override
    public UserDetails loadUserByUsername(final String username) throws UsernameNotFoundException {
        if (username == null || username.isBlank()) {
            throw new UsernameNotFoundException("Username must not be blank");
        }

        final Person person = this.personRepository
                .findByEmailIgnoreCase(username.strip())
                .orElseThrow(() -> new UsernameNotFoundException("Person with email " + username + " does not exist"));

        return new ApplicationUserDetails(
                person.getId(),
                person.getEmail(),
                person.getPasswordHash(),
                person.getPersonType()
        );
    }
}