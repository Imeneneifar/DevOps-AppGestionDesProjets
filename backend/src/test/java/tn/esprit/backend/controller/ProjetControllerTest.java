package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDto;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    IProjetService projetService;

    @InjectMocks
    ProjetController controller;

    @Test
    void addProjet() {
        Projet projet = new Projet();
        when(projetService.addProjet(any(Projet.class))).thenReturn(projet);

        assertSame(projet, controller.addProjet(new ProjetDto(5L, "Jenkins")));

        // le DTO a bien ete converti en entite
        ArgumentCaptor<Projet> envoye = ArgumentCaptor.forClass(Projet.class);
        verify(projetService).addProjet(envoye.capture());
        assertEquals(5L, envoye.getValue().getId());
        assertEquals("Jenkins", envoye.getValue().getSujet());
    }

    @Test
    void updateProjet() {
        Projet projet = new Projet();
        when(projetService.updateProjet(any(Projet.class))).thenReturn(projet);

        assertSame(projet, controller.updateProjet(new ProjetDto(5L, "Jenkins")));

        // le DTO a bien ete converti en entite
        ArgumentCaptor<Projet> envoye = ArgumentCaptor.forClass(Projet.class);
        verify(projetService).updateProjet(envoye.capture());
        assertEquals(5L, envoye.getValue().getId());
        assertEquals("Jenkins", envoye.getValue().getSujet());
    }

    @Test
    void deleteProjet() {
        controller.deleteProjet(1L);

        verify(projetService).deleteProjet(1L);
    }

    @Test
    void getProjetById() {
        Projet projet = new Projet();
        when(projetService.getProjetById(1L)).thenReturn(projet);

        assertSame(projet, controller.getProjetById(1L));
    }

    @Test
    void getAllProjets() {
        List<Projet> liste = List.of(new Projet(), new Projet());
        when(projetService.getAllProjets()).thenReturn(liste);

        assertEquals(liste, controller.getAllProjets());
    }
}
