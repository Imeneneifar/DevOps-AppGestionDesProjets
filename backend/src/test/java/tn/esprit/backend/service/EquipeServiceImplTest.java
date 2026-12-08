package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.EquipeServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    EquipeRepository equipeRepository;

    @Mock
    EntrepriseRepository entrepriseRepository;

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    EquipeServiceImpl service;

    @Test
    void addEquipe() {
        Equipe equipe = new Equipe();
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertSame(equipe, service.addEquipe(equipe));
    }

    @Test
    void updateEquipe() {
        Equipe equipe = new Equipe();
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertSame(equipe, service.updateEquipe(equipe));
    }

    @Test
    void deleteEquipe() {
        service.deleteEquipe(1L);

        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getEquipeById_existant() {
        Equipe equipe = new Equipe();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));

        assertSame(equipe, service.getEquipeById(1L));
    }

    @Test
    void getEquipeById_inexistant() {
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(service.getEquipeById(99L));
    }

    @Test
    void getAllEquipes() {
        List<Equipe> liste = List.of(new Equipe(), new Equipe());
        when(equipeRepository.findAll()).thenReturn(liste);

        assertEquals(liste, service.getAllEquipes());
    }

    @Test
    void getEquipesByEntreprise() {
        List<Equipe> liste = List.of(new Equipe());
        when(equipeRepository.findByEntrepriseId(1L)).thenReturn(liste);

        assertEquals(liste, service.getEquipesByEntreprise(1L));
    }

    @Test
    void assignEquipeToEntreprise() {
        Equipe equipe = new Equipe();
        Entreprise entreprise = new Entreprise();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe resultat = service.assignEquipeToEntreprise(1L, 2L);

        assertSame(entreprise, resultat.getEntreprise());
        verify(equipeRepository).save(equipe);
    }

    @Test
    void assignEquipeToProjet() {
        Equipe equipe = new Equipe();
        Projet projet = new Projet();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(2L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe resultat = service.assignEquipeToProjet(1L, 2L);

        assertTrue(resultat.getProjets().contains(projet));
        verify(equipeRepository).save(equipe);
    }
}
