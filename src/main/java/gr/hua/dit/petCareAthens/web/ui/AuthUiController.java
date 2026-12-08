package gr.hua.dit.petCareAthens.web.ui;

import gr.hua.dit.petCareAthens.core.model.Person;
import gr.hua.dit.petCareAthens.core.model.PersonType;
import gr.hua.dit.petCareAthens.core.repository.PersonRepository;
import gr.hua.dit.petCareAthens.core.security.CurrentUser;
import gr.hua.dit.petCareAthens.core.security.CurrentUserProvider;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Objects;

@Controller
public class AuthUiController {

    private final CurrentUserProvider currentUserProvider;
    private final PasswordEncoder passwordEncoder;
    private final PersonRepository personRepository;

    public AuthUiController(final CurrentUserProvider currentUserProvider,
                            final PasswordEncoder passwordEncoder, PersonRepository personRepository) {
        this.currentUserProvider = Objects.requireNonNull(currentUserProvider);
        this.passwordEncoder = Objects.requireNonNull(passwordEncoder);
        this.personRepository = Objects.requireNonNull(personRepository);;
    }

    @GetMapping("/")
    public String home(final Model model) {
        currentUserProvider.getCurrentUser().ifPresent(user -> model.addAttribute("currentUser", user));
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @PostMapping("/register")
    public String handleRegister(@RequestParam("fullname") final String fullname,
                                 @RequestParam("personId") final String personId,
                                 @RequestParam("phone") final String phone,
                                 @RequestParam("email") final String email,
                                 @RequestParam("password") final String password,
                                 @RequestParam("type") final PersonType type,
                                 final Model model) {
        try {
            final String normalizedFullname = fullname == null ? "" : fullname.trim();
            final String normalizedPersonId = personId == null ? "" : personId.trim();
            final String normalizedPhone = phone == null ? "" : phone.trim();
            final String normalizedEmail = email == null ? "" : email.trim().toLowerCase();

            if (normalizedFullname.isBlank() || normalizedPersonId.isBlank()
                    || normalizedPhone.isBlank() || normalizedEmail.isBlank()
                    || password == null || password.isBlank() || type == null) {
                model.addAttribute("errorMessage", "Όλα τα πεδία είναι υποχρεωτικά.");
                return "register";
            }

            if (personRepository.existsByEmailIgnoreCase(normalizedEmail)) {
                model.addAttribute("errorMessage", "Υπάρχει ήδη λογαριασμός με αυτό το email.");
                return "register";
            }

            if (personRepository.existsByPhone(normalizedPhone)) {
                model.addAttribute("errorMessage", "Υπάρχει ήδη χρήστης με αυτό το τηλέφωνο.");
                return "register";
            }

            if (personRepository.existsByPersonIdIgnoreCase(normalizedPersonId)) {
                model.addAttribute("errorMessage", "Υπάρχει ήδη χρήστης με αυτό το ID.");
                return "register";
            }

            final String encodedPassword = passwordEncoder.encode(password);

            final Person person = new Person();
            person.setFullname(normalizedFullname);
            person.setPersonId(normalizedPersonId);
            person.setPhone(normalizedPhone);
            person.setEmail(normalizedEmail);
            person.setPersonType(type);
            person.setPasswordHash(encodedPassword);

            personRepository.save(person);

            return "redirect:/login?registered";
        } catch (IllegalArgumentException | IllegalStateException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            return "register";
        }
    }

    @GetMapping("/profile")
    public String profile(final Model model) {
        final CurrentUser currentUser = currentUserProvider.getCurrentUser().orElse(null);
        model.addAttribute("currentUser", currentUser);
        return "profile";
    }
}