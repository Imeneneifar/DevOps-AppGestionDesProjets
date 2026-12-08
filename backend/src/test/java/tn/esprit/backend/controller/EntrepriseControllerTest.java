package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDto;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    IEntrepriseService entrepriseService;

    @InjectMocks
    EntrepriseController controller;

    @Test
    void addEntreprise() {
        Entreprise entreprise = new Entreprise();
        when(entrepriseService.addEntreprise(any(Entreprise.class))).thenReturn(entreprise);

        assertSame(entreprise, controller.addEntreprise(new EntrepriseDto(5L, "Esprit", "Ariana")));

        // le DTO a bien ete converti en entite
        ArgumentCaptor<Entreprise> envoye = ArgumentCaptor.forClass(Entreprise.class);
        verify(entrepriseService).addEntreprise(envoye.capture());
        assertEquals(5L, envoye.getValue().getId());
        assertEquals("Esprit", envoye.getValue().getNom());
        assertEquals("Ariana", envoye.getValue().getAdresse());
    }

    @Test
    void updateEntreprise() {
        Entreprise entreprise = new Entreprise();
        when(entrepriseService.updateEntreprise(any(Entreprise.class))).thenReturn(entreprise);

        assertSame(entreprise, controller.updateEntreprise(new EntrepriseDto(5L, "Esprit", "Ariana")));

        // le DTO a bien ete converti en entite
        ArgumentCaptor<Entreprise> envoye = ArgumentCaptor.forClass(Entreprise.class);
        verify(entrepriseService).updateEntreprise(envoye.capture());
        assertEquals(5L, envoye.getValue().getId());
        assertEquals("Esprit", envoye.getValue().getNom());
        assertEquals("Ariana", envoye.getValue().getAdresse());
    }

    @Test
    void deleteEntreprise() {
        controller.deleteEntreprise(1L);

        verify(entrepriseService).deleteEntreprise(1L);
    }

    @Test
    void getEntrepriseById() {
        Entreprise entreprise = new Entreprise();
        when(entrepriseService.getEntrepriseById(1L)).thenReturn(entreprise);

        assertSame(entreprise, controller.getEntrepriseById(1L));
    }

    @Test
    void getAllEntreprises() {
        List<Entreprise> liste = List.of(new Entreprise(), new Entreprise());
        when(entrepriseService.getAllEntreprises()).thenReturn(liste);

        assertEquals(liste, controller.getAllEntreprises());
    }
}
