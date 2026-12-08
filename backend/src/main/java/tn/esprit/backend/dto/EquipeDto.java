package tn.esprit.backend.dto;

import tn.esprit.backend.entity.Equipe;

/** Donnees acceptees dans le corps JSON : le client ne manipule plus directement l'entite JPA. */
public record EquipeDto(Long id, String nom, String specialite, EntrepriseDto entreprise) {

    public Equipe toEntity() {
        Equipe equipe = new Equipe();
        equipe.setId(id);
        equipe.setNom(nom);
        equipe.setSpecialite(specialite);
        if (entreprise != null) {
            equipe.setEntreprise(entreprise.toEntity());
        }
        return equipe;
    }
}
