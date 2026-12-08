package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDto;
import tn.esprit.backend.dto.EquipeDto;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    IEquipeService equipeService;

    @InjectMocks
    EquipeController controller;

    @Test
    void addEquipe() {
        Equipe equipe = new Equipe();
        when(equipeService.addEquipe(any(Equipe.class))).thenReturn(equipe);

        assertSame(equipe, controller.addEquipe(new EquipeDto(5L, "Equipe A", "DevOps", new EntrepriseDto(2L, "Esprit", "Ariana"))));

        // le DTO a bien ete converti en entite
        ArgumentCaptor<Equipe> envoye = ArgumentCaptor.forClass(Equipe.class);
        verify(equipeService).addEquipe(envoye.capture());
        assertEquals(5L, envoye.getValue().getId());
        assertEquals("Equipe A", envoye.getValue().getNom());
        assertEquals("DevOps", envoye.getValue().getSpecialite());
        assertEquals(2L, envoye.getValue().getEntreprise().getId());
    }

    @Test
    void updateEquipe() {
        Equipe equipe = new Equipe();
        when(equipeService.updateEquipe(any(Equipe.class))).thenReturn(equipe);

        assertSame(equipe, controller.updateEquipe(new EquipeDto(5L, "Equipe A", "DevOps", null)));

        // le DTO a bien ete converti en entite
        ArgumentCaptor<Equipe> envoye = ArgumentCaptor.forClass(Equipe.class);
        verify(equipeService).updateEquipe(envoye.capture());
        assertEquals(5L, envoye.getValue().getId());
        assertEquals("Equipe A", envoye.getValue().getNom());
        assertEquals("DevOps", envoye.getValue().getSpecialite());
        assertNull(envoye.getValue().getEntreprise());
    }

    @Test
    void deleteEquipe() {
        controller.deleteEquipe(1L);

        verify(equipeService).deleteEquipe(1L);
    }

    @Test
    void getEquipeById() {
        Equipe equipe = new Equipe();
        when(equipeService.getEquipeById(1L)).thenReturn(equipe);

        assertSame(equipe, controller.getEquipeById(1L));
    }

    @Test
    void getAllEquipes() {
        List<Equipe> liste = List.of(new Equipe(), new Equipe());
        when(equipeService.getAllEquipes()).thenReturn(liste);

        assertEquals(liste, controller.getAllEquipes());
    }

    @Test
    void getEquipesByEntreprise() {
        List<Equipe> liste = List.of(new Equipe());
        when(equipeService.getEquipesByEntreprise(1L)).thenReturn(liste);

        assertEquals(liste, controller.getEquipesByEntreprise(1L));
    }

    @Test
    void assignEquipeToEntreprise() {
        Equipe equipe = new Equipe();
        when(equipeService.assignEquipeToEntreprise(1L, 2L)).thenReturn(equipe);

        assertSame(equipe, controller.assignEquipeToEntreprise(1L, 2L));
    }

    @Test
    void assignEquipeToProjet() {
        Equipe equipe = new Equipe();
        when(equipeService.assignEquipeToProjet(1L, 2L)).thenReturn(equipe);

        assertSame(equipe, controller.assignEquipeToProjet(1L, 2L));
    }
}
