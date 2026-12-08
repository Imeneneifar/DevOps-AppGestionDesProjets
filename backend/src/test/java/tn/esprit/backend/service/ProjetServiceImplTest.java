package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetServiceImpl service;

    @Test
    void addProjet() {
        Projet projet = new Projet();
        when(projetRepository.save(projet)).thenReturn(projet);

        assertSame(projet, service.addProjet(projet));
    }

    @Test
    void updateProjet() {
        Projet projet = new Projet();
        when(projetRepository.save(projet)).thenReturn(projet);

        assertSame(projet, service.updateProjet(projet));
    }

    @Test
    void deleteProjet() {
        service.deleteProjet(1L);

        verify(projetRepository).deleteById(1L);
    }

    @Test
    void getProjetById_existant() {
        Projet projet = new Projet();
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));

        assertSame(projet, service.getProjetById(1L));
    }

    @Test
    void getProjetById_inexistant() {
        when(projetRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(service.getProjetById(99L));
    }

    @Test
    void getAllProjets() {
        List<Projet> liste = List.of(new Projet(), new Projet());
        when(projetRepository.findAll()).thenReturn(liste);

        assertEquals(liste, service.getAllProjets());
    }
}
