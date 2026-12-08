package tn.esprit.backend.dto;

import tn.esprit.backend.entity.Projet;

/** Donnees acceptees dans le corps JSON : le client ne manipule plus directement l'entite JPA. */
public record ProjetDto(Long id, String sujet) {

    public Projet toEntity() {
        Projet projet = new Projet();
        projet.setId(id);
        projet.setSujet(sujet);
        return projet;
    }
}
