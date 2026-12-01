package gr.hua.dit.petCareAthens.core.security;

import gr.hua.dit.petCareAthens.core.model.PersonType;

public record CurrentUser(long id, String email, PersonType type) {

}
