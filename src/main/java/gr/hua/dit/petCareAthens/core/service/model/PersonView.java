package gr.hua.dit.petCareAthens.core.service.model;

import gr.hua.dit.petCareAthens.core.model.PersonType;

public record PersonView(long id,
                         String personId,
                         String fullname,
                         String phone,
                         String email,
                         PersonType personType) {
}
