package gr.hua.dit.petCareAthens.core.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(name = "person", uniqueConstraints = {
        @UniqueConstraint(name = "uk_person_id", columnNames = "person_id"),
        @UniqueConstraint(name = "uk_person_email", columnNames = "email"),
        @UniqueConstraint(name = "uk_person_phone_number", columnNames = "phone_number")
},indexes = {
        @Index(name = "idx_person_type", columnList = "type"),
        @Index(name = "idx_person_fullname", columnList = "full_name")
}
)
public final class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id")
    private Long id;

    @NotNull
    @NotBlank
    @Size(max = 20)
    @Column(name = "person_id", nullable = false, length = 20)
    private String personId;


    @NotNull
    @NotBlank
    @Size(max = 100)
    @Column(name = "full_name", nullable = false, length = 100)
    private String fullname;

    @NotNull
    @NotBlank
    @Email
    @Size(max = 100)
    @Column(name = "email",nullable = false, length = 100)
    private String email;

    @NotNull
    @NotBlank
    @Size(max = 18)
    @Column(name = "phone_number",nullable = false,length = 18)
    private String phone;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false, length = 20)
    private PersonType personType;

    @NotNull
    @NotBlank
    @Size(max = 255)
    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @CreationTimestamp
    @Column(name = "created_at",nullable = false , updatable = false)
    private Instant createdAt;

    public Person(){

    }
    public Person(Long id,String personId, String fullname, String email, String phone, PersonType personType, String passwordHash, Instant createdAt){
        this.setId(id);
        this.personId = personId;
        this.setFullname(fullname);;
        this.setEmail(email);
        this.setPhone(phone);
        this.setPersonType(personType);
        this.setPasswordHash(passwordHash);
        this.setCreatedAt(createdAt);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPersonId() {
        return personId;
    }

    public void setPersonId(String personId) {
        this.personId = personId;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public PersonType getPersonType() {
        return personType;
    }

    public void setPersonType(PersonType personType) {
        this.personType = personType;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString(){
        return "Person: "+ "id = "+ id +", personId = " +personId
                +", type = " + personType;
    }

}
