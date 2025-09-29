package org.groupe11.lespetitsanges.Entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Enfant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private String sexe;
    private LocalDate dateNaissance;
    private String niveauEtude;
    private String photoProfil;
    private String etat_sante;
    private String adresse;
    private boolean actif;
    @Column(nullable = false)
    private String emailParent;


    @ManyToOne
    private Parent parent;

    @ManyToOne
    private Association association;

    @OneToMany(mappedBy = "enfant")
    private List<ParrainEnfant> parrains;

    @OneToMany(mappedBy = "enfant")
    private List<Besoin> besoins;

    @OneToMany(mappedBy = "enfant")
    private List<RapportScolaire> rapportsScolaires;

    // Un enfant peut être concerné par plusieurs demandes
    @ManyToMany(mappedBy = "enfants")
    private List<Demande> demandes;

    @OneToMany(mappedBy = "enfant")
    private List<BesoinEnfant> besoinsEnfants;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getSexe() {
        return sexe;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getNiveauEtude() {
        return niveauEtude;
    }

    public void setNiveauEtude(String niveauEtude) {
        this.niveauEtude = niveauEtude;
    }

    public String getPhotoProfil() {
        return photoProfil;
    }

    public void setPhotoProfil(String photoProfil) {
        this.photoProfil = photoProfil;
    }

    public String getEtat_sante() {
        return etat_sante;
    }

    public void setEtat_sante(String etat_sante) {
        this.etat_sante = etat_sante;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public boolean isActif() {
        return actif;
    }

    public void setActif(boolean actif) {
        this.actif = actif;
    }

    public Parent getParent() {
        return parent;
    }

    public void setParent(Parent parent) {
        this.parent = parent;
    }

    public Association getAssociation() {
        return association;
    }

    public void setAssociation(Association association) {
        this.association = association;
    }

    public List<Besoin> getBesoins() {
        return besoins;
    }

    public void setBesoins(List<Besoin> besoins) {
        this.besoins = besoins;
    }

    public List<RapportScolaire> getRapportsScolaires() {
        return rapportsScolaires;
    }

    public void setRapportsScolaires(List<RapportScolaire> rapportsScolaires) {
        this.rapportsScolaires = rapportsScolaires;
    }

    public List<ParrainEnfant> getParrains() {
        return parrains;
    }

    public void setParrains(List<ParrainEnfant> parrains) {
        this.parrains = parrains;
    }

    public List<Demande> getDemandes() {
        return demandes;
    }

    public void setDemandes(List<Demande> demandes) {
        this.demandes = demandes;
    }

    public List<BesoinEnfant> getBesoinsEnfants() {
        return besoinsEnfants;
    }

    public void setBesoinsEnfants(List<BesoinEnfant> besoinsEnfants) {
        this.besoinsEnfants = besoinsEnfants;
    }

    public String getEmailParent() {
        return emailParent;
    }

    public void setEmailParent(String emailParent) {
        this.emailParent = emailParent;
    }
}

