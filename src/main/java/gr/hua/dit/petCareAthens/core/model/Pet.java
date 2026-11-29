package gr.hua.dit.petCareAthens.core.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "pet", uniqueConstraints = {
        @UniqueConstraint(name = "uk_pet_id", columnNames = "pet_id")
}, indexes = {
        @Index(name = "idx_pet_type", columnList = "type"),
        @Index(name = "idx_pet_name", columnList = "name"),
        @Index(name = "idx_pet_owner", columnList = "owner_id")
})


public final class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id")
    private Long id;

    @NotNull
    @NotBlank
    @Size(max = 20)
    @Column(name = "pet_id", nullable = false, length = 20)
    private String petId;

    @NotNull
    @NotBlank
    @Size(max = 100)
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false, length = 20)
    private PetType petType;

    @NotNull
    @Min(0)
    @Column(name = "age", nullable = false)
    private int age;

    @NotNull
    @ManyToOne(fetch =  FetchType.LAZY, optional = false)
    @JoinColumn(name = "owner_id", nullable = false, foreignKey = @ForeignKey(name = "fk_pet_owner"))
    private Person owner;


    public Pet(){

    }
    public Pet(Long id, String petId, String name, PetType petType, int age, Person owner){
        this.setId(id);
        this.setPetId(petId);
        this.setName(name);
        this.setPetType(petType);
        this.setAge(age);
        this.setOwner(owner);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPetId() {
        return petId;
    }

    public void setPetId(String petId) {
        this.petId = petId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public PetType getPetType() {
        return petType;
    }

    public void setPetType(PetType petType) {
        this.petType = petType;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Person getOwner() {
        return owner;
    }

    public void setOwner(Person owner) {
        this.owner = owner;
    }

    @Override
    public String toString(){
        return "Pet: " + "id = "+ id + ", petId = " + petId +
                ", type = " + petType;

    }

}
