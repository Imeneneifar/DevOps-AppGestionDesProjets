package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetDetailleServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    ProjetDetailleRepository projetDetailleRepository;

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetDetailleServiceImpl service;

    @Test
    void addProjetDetaille() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        when(projetDetailleRepository.save(projetDetaille)).thenReturn(projetDetaille);

        assertSame(projetDetaille, service.addProjetDetaille(projetDetaille));
    }

    @Test
    void updateProjetDetaille() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        when(projetDetailleRepository.save(projetDetaille)).thenReturn(projetDetaille);

        assertSame(projetDetaille, service.updateProjetDetaille(projetDetaille));
    }

    @Test
    void deleteProjetDetaille() {
        service.deleteProjetDetaille(1L);

        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void getProjetDetailleById_existant() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(projetDetaille));

        assertSame(projetDetaille, service.getProjetDetailleById(1L));
    }

    @Test
    void getProjetDetailleById_inexistant() {
        when(projetDetailleRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(service.getProjetDetailleById(99L));
    }

    @Test
    void getAllProjetsDetailles() {
        List<ProjetDetaille> liste = List.of(new ProjetDetaille(), new ProjetDetaille());
        when(projetDetailleRepository.findAll()).thenReturn(liste);

        assertEquals(liste, service.getAllProjetsDetailles());
    }

    @Test
    void getProjetDetaillesByProjet() {
        List<ProjetDetaille> liste = List.of(new ProjetDetaille());
        when(projetDetailleRepository.findByProjetId(1L)).thenReturn(liste);

        assertEquals(liste, service.getProjetDetaillesByProjet(1L));
    }

    @Test
    void assignProjetDetailleToProjet() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        Projet projet = new Projet();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(projetDetaille));
        when(projetRepository.findById(2L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(projetDetaille)).thenReturn(projetDetaille);

        ProjetDetaille resultat = service.assignProjetDetailleToProjet(1L, 2L);

        assertSame(projet, resultat.getProjet());
        verify(projetDetailleRepository).save(projetDetaille);
    }
}
