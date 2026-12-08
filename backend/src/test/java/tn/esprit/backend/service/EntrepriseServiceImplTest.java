package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    EntrepriseRepository entrepriseRepository;

    @InjectMocks
    EntrepriseServiceImpl service;

    @Test
    void addEntreprise() {
        Entreprise entreprise = new Entreprise();
        when(entrepriseRepository.save(entreprise)).thenReturn(entreprise);

        assertSame(entreprise, service.addEntreprise(entreprise));
    }

    @Test
    void updateEntreprise() {
        Entreprise entreprise = new Entreprise();
        when(entrepriseRepository.save(entreprise)).thenReturn(entreprise);

        assertSame(entreprise, service.updateEntreprise(entreprise));
    }

    @Test
    void deleteEntreprise() {
        service.deleteEntreprise(1L);

        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void getEntrepriseById_existant() {
        Entreprise entreprise = new Entreprise();
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entreprise));

        assertSame(entreprise, service.getEntrepriseById(1L));
    }

    @Test
    void getEntrepriseById_inexistant() {
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(service.getEntrepriseById(99L));
    }

    @Test
    void getAllEntreprises() {
        List<Entreprise> liste = List.of(new Entreprise(), new Entreprise());
        when(entrepriseRepository.findAll()).thenReturn(liste);

        assertEquals(liste, service.getAllEntreprises());
    }
}
