package ca.hccis.valorant.rest;

import ca.hccis.valorant.jpa.entity.ValorantMatch;
import ca.hccis.valorant.repositories.ValorantMatchRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Unit tests for the Valorant Match REST service. The repository is mocked
 * so the tests do not use the real database.
 *
 * @author Prabin Bhomjan
 * @since 20261204
 */
@ExtendWith(MockitoExtension.class)
class ValorantMatchServiceTest {

    @Mock
    private ValorantMatchRepository repo;

    @InjectMocks
    private ValorantMatchService service;

    //Helper to build a match with valid values.
    private ValorantMatch createValidMatch() {
        ValorantMatch match = new ValorantMatch();
        match.setPlayerName("SamplePlayer#001");
        match.setAgent("Jett");
        match.setMapName("Ascent");
        match.setKills(20);
        match.setDeaths(14);
        match.setAssists(8);
        match.setDamage(3200);
        match.setRounds(21);
        match.setKastRounds(16);
        return match;
    }

    @Test
    void create_validMatch_returns201() {
        ValorantMatch match = createValidMatch();
        BindingResult bindingResult = new BeanPropertyBindingResult(match, "valorantMatch");
        when(repo.save(any(ValorantMatch.class))).thenReturn(match);

        ResponseEntity<?> response = service.create(match, bindingResult);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        verify(repo).save(match);
    }

    @Test
    void create_invalidField_returns400AndDoesNotSave() {
        ValorantMatch match = createValidMatch();
        BindingResult bindingResult = new BeanPropertyBindingResult(match, "valorantMatch");
        //Pretend @Valid found a problem with kills.
        bindingResult.rejectValue("kills", "Min", "must be greater than or equal to 0");

        ResponseEntity<?> response = service.create(match, bindingResult);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        verify(repo, never()).save(any(ValorantMatch.class));
    }

    @Test
    void create_kastGreaterThanRounds_returns400AndDoesNotSave() {
        ValorantMatch match = createValidMatch();
        match.setKastRounds(25); //more than the 21 rounds played
        BindingResult bindingResult = new BeanPropertyBindingResult(match, "valorantMatch");

        ResponseEntity<?> response = service.create(match, bindingResult);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        verify(repo, never()).save(any(ValorantMatch.class));
    }

    @Test
    void getById_existingMatch_returns200() {
        ValorantMatch match = createValidMatch();
        match.setMatchId(1);
        when(repo.findById(1)).thenReturn(Optional.of(match));

        ResponseEntity<ValorantMatch> response = service.getById(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("SamplePlayer#001", response.getBody().getPlayerName());
    }

    @Test
    void getById_missingMatch_returns404() {
        when(repo.findById(9999)).thenReturn(Optional.empty());

        ResponseEntity<ValorantMatch> response = service.getById(9999);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void delete_missingMatch_returns404() {
        when(repo.findById(9999)).thenReturn(Optional.empty());

        ResponseEntity<Void> response = service.delete(9999);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}