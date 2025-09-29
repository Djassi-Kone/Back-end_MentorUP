package org.groupe11.lespetitsanges.Entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RapportScolaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Enfant enfant;

    private String trimestre;
    private LocalDate annee;
    private int absence;
    private String remarque;
    private String niveauAnnee;
    private Double moyenneGeneral;
    private String photoEnfant;
    private LocalDate dateCreation;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Enfant getEnfant() {
        return enfant;
    }

    public void setEnfant(Enfant enfant) {
        this.enfant = enfant;
    }

    public String getTrimestre() {
        return trimestre;
    }

    public void setTrimestre(String trimestre) {
        this.trimestre = trimestre;
    }

    public LocalDate getAnnee() {
        return annee;
    }

    public void setAnnee(LocalDate annee) {
        this.annee = annee;
    }

    public int getAbsence() {
        return absence;
    }

    public void setAbsence(int absence) {
        this.absence = absence;
    }

    public String getRemarque() {
        return remarque;
    }

    public void setRemarque(String remarque) {
        this.remarque = remarque;
    }

    public String getNiveauAnnee() {
        return niveauAnnee;
    }

    public void setNiveauAnnee(String niveauAnnee) {
        this.niveauAnnee = niveauAnnee;
    }

    public Double getMoyenneGeneral() {
        return moyenneGeneral;
    }

    public void setMoyenneGeneral(Double moyenneGeneral) {
        this.moyenneGeneral = moyenneGeneral;
    }

    public String getPhotoEnfant() {
        return photoEnfant;
    }

    public void setPhotoEnfant(String photoEnfant) {
        this.photoEnfant = photoEnfant;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }
}

