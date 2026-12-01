package gr.hua.dit.petCareAthens.core.security;

import gr.hua.dit.petCareAthens.core.model.PersonType;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Objects;

public final class ApplicationUserDetails implements UserDetails {

    private final long personId;
    private final String email;
    private final String passwordHash;
    private final PersonType type;

    public ApplicationUserDetails(final long personId,
                                  final String email,
                                  final String passwordHash,
                                  final PersonType type) {
        if (personId <= 0) {
            throw new IllegalArgumentException("personId must be positive");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("email must not be blank");
        }
        if (passwordHash == null || passwordHash.isBlank()) {
            throw new IllegalArgumentException("passwordHash must not be blank");
        }
        Objects.requireNonNull(type, "type must not be null");

        this.personId = personId;
        this.email = email;
        this.passwordHash = passwordHash;
        this.type = type;
    }

    public long personId() {
        return this.personId;
    }

    public PersonType type() {
        return this.type;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        final String role = switch (this.type) {
            case OWNER -> "ROLE_OWNER";
            case VET -> "ROLE_VET";
        };
        return List.of(new SimpleGrantedAuthority(role));
    }

    @Override
    public String getPassword() {
        return this.passwordHash;
    }

    @Override
    public String getUsername() {
        return this.email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
