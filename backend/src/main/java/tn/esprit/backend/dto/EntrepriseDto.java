package tn.esprit.backend.dto;

import tn.esprit.backend.entity.Entreprise;

/** Donnees acceptees dans le corps JSON : le client ne manipule plus directement l'entite JPA. */
public record EntrepriseDto(Long id, String nom, String adresse) {

    public Entreprise toEntity() {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(id);
        entreprise.setNom(nom);
        entreprise.setAdresse(adresse);
        return entreprise;
    }
}
