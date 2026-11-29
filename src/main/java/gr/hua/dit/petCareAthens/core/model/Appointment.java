package gr.hua.dit.petCareAthens.core.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;


@Entity
@Table(name = "appointment", indexes = {
        @Index(name = "idx_appointment_status", columnList = "status"),
        @Index(name = "idx_appointment_owner", columnList = "owner_id"),
        @Index(name = "idx_appointment_vet", columnList = "vet_id"),
        @Index(name = "idx_appointment_pet", columnList = "pet_id"),
        @Index(name = "idx_appointment_date", columnList = "appointment_date"),
        @Index(name = "idx_appointment_queued_at", columnList = "queued_at")
})


public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id")
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "owner_id", nullable = false, foreignKey = @ForeignKey(name = "fk_appointment_owner"))
    private Person owner;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vet_id", nullable = false, foreignKey = @ForeignKey(name = "fk_appointment_vet"))
    private Person vet;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pet_id", nullable = false, foreignKey = @ForeignKey(name = "fk_appointment_pet"))
    private Pet pet;

    @NotNull
    @Column(name = "appointment_date", nullable = false)
    private Instant date;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private AppointmentStatus status;

    @NotNull
    @NotBlank
    @Size(max = 255)
    @Column(name = "reason_for_appointment", length = 255)
    private String reasonForAppointment;

    @Size(max = 1000)
    @Column(name = "vet_notes", length = 1000)
    private String vetNotes;

    @CreationTimestamp
    @Column(name = "queued_at", nullable = false, updatable = false)
    private Instant queuedAt;

    @Column(name = "completed_at")
    private Instant completedAt;


    public Appointment(){

    }

    public Appointment(Long id,Person owner, Person vet, Pet pet, Instant date, AppointmentStatus status, String reasonForAppointment, String vetNotes, Instant queuedAt, Instant completedAt){
        this.setId(id);
        this.setOwner(owner);
        this.setVet(vet);
        this.setPet(pet);
        this.setDate(date);
        this.setStatus(status);
        this.setReasonForAppointment(reasonForAppointment);
        this.setVetNotes(vetNotes);
        this.setQueuedAt(queuedAt);
        this.setCompletedAt(completedAt);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Person getOwner() {
        return owner;
    }

    public void setOwner(Person owner) {
        this.owner = owner;
    }

    public Person getVet() {
        return vet;
    }

    public void setVet(Person vet) {
        this.vet = vet;
    }

    public Instant getDate() {
        return date;
    }

    public void setDate(Instant date) {
        this.date = date;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    public String getReasonForAppointment() {
        return reasonForAppointment;
    }

    public void setReasonForAppointment(String reasonForAppointment) {
        this.reasonForAppointment = reasonForAppointment;
    }

    public Instant getQueuedAt() {
        return queuedAt;
    }

    public void setQueuedAt(Instant queuedAt) {
        this.queuedAt = queuedAt;
    }

    public Instant getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(Instant completedAt) {
        this.completedAt = completedAt;
    }

    public Pet getPet() {
        return pet;
    }

    public void setPet(Pet pet) {
        this.pet = pet;
    }

    public String getVetNotes() {
        return vetNotes;
    }

    public void setVetNotes(String vetNotes) {
        this.vetNotes = vetNotes;
    }

    @Override
    public String toString(){
        final StringBuffer sb = new StringBuffer("Appointment: ");
        sb.append("id = ").append(id);
        sb.append(", Owner = ").append(owner);
        sb.append(", vet = ").append(vet);
        sb.append(", pet = ").append(pet);
        sb.append(", date = ").append(date);
        sb.append(", reasonForAppointment = ").append(reasonForAppointment);
        sb.append(", vetNotes = ").append(vetNotes);
        sb.append(", queuedAt = ").append(queuedAt);
        sb.append(", completedAt = ").append(completedAt);
        return sb.toString();
    }

}
