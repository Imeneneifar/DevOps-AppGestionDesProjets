package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDetailleDto;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    IProjetDetailleService projetDetailleService;

    @InjectMocks
    ProjetDetailleController controller;

    @Test
    void addProjetDetaille() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        when(projetDetailleService.addProjetDetaille(any(ProjetDetaille.class))).thenReturn(projetDetaille);

        assertSame(projetDetaille, controller.addProjetDetaille(new ProjetDetailleDto(5L, "Pipeline", "Spring", 100.0, LocalDate.of(2026, 12, 8))));

        // le DTO a bien ete converti en entite
        ArgumentCaptor<ProjetDetaille> envoye = ArgumentCaptor.forClass(ProjetDetaille.class);
        verify(projetDetailleService).addProjetDetaille(envoye.capture());
        assertEquals(5L, envoye.getValue().getId());
        assertEquals("Pipeline", envoye.getValue().getDescription());
        assertEquals("Spring", envoye.getValue().getTechnologie());
        assertEquals(100.0, envoye.getValue().getCoutProvisoire());
        assertEquals(LocalDate.of(2026, 12, 8), envoye.getValue().getDateDebut());
    }

    @Test
    void updateProjetDetaille() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        when(projetDetailleService.updateProjetDetaille(any(ProjetDetaille.class))).thenReturn(projetDetaille);

        assertSame(projetDetaille, controller.updateProjetDetaille(new ProjetDetailleDto(5L, "Pipeline", "Spring", 100.0, LocalDate.of(2026, 12, 8))));

        // le DTO a bien ete converti en entite
        ArgumentCaptor<ProjetDetaille> envoye = ArgumentCaptor.forClass(ProjetDetaille.class);
        verify(projetDetailleService).updateProjetDetaille(envoye.capture());
        assertEquals(5L, envoye.getValue().getId());
        assertEquals("Pipeline", envoye.getValue().getDescription());
        assertEquals("Spring", envoye.getValue().getTechnologie());
        assertEquals(100.0, envoye.getValue().getCoutProvisoire());
        assertEquals(LocalDate.of(2026, 12, 8), envoye.getValue().getDateDebut());
    }

    @Test
    void deleteProjetDetaille() {
        controller.deleteProjetDetaille(1L);

        verify(projetDetailleService).deleteProjetDetaille(1L);
    }

    @Test
    void getProjetDetailleById() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        when(projetDetailleService.getProjetDetailleById(1L)).thenReturn(projetDetaille);

        assertSame(projetDetaille, controller.getProjetDetailleById(1L));
    }

    @Test
    void getAllProjetsDetailles() {
        List<ProjetDetaille> liste = List.of(new ProjetDetaille(), new ProjetDetaille());
        when(projetDetailleService.getAllProjetsDetailles()).thenReturn(liste);

        assertEquals(liste, controller.getAllProjetsDetailles());
    }

    @Test
    void getProjetDetaillesByProjet() {
        List<ProjetDetaille> liste = List.of(new ProjetDetaille());
        when(projetDetailleService.getProjetDetaillesByProjet(1L)).thenReturn(liste);

        assertEquals(liste, controller.getProjetDetaillesByProjet(1L));
    }

    @Test
    void assignProjetDetailleToProjet() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        when(projetDetailleService.assignProjetDetailleToProjet(1L, 2L)).thenReturn(projetDetaille);

        assertSame(projetDetaille, controller.assignProjetDetailleToProjet(1L, 2L));
    }
}
