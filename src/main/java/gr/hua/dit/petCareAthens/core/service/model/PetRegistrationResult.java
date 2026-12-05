package gr.hua.dit.petCareAthens.core.service.model;

public record PetRegistrationResult(boolean created,
                                    String reason,
                                    PetView petView)
{
    public static PetRegistrationResult success(final PetView petView){
        if(petView == null) throw new NullPointerException();
        return new PetRegistrationResult(true, null, petView);
    }

    public static PetRegistrationResult fail(final String reason){
        if(reason == null) throw new NullPointerException();
        if(reason.isBlank()) throw new IllegalArgumentException();
        return new PetRegistrationResult(false, reason, null);
    }
}
