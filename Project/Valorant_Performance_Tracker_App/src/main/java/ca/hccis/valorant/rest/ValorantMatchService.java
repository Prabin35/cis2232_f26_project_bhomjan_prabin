package ca.hccis.valorant.rest;

import ca.hccis.valorant.bo.ValorantMatchValidationBO;
import ca.hccis.valorant.jpa.entity.ValorantMatch;
import ca.hccis.valorant.repositories.ValorantMatchRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * REST service for accessing Valorant matches.
 * Base path: /api/ValorantMatchService/v1/matches
 *
 * @author Prabin Bhomjan
 * @since 20260928
 */
@RestController
@RequestMapping("/api/ValorantMatchService/v1/matches")
public class ValorantMatchService {

    private final ValorantMatchRepository repo;

    @Autowired
    public ValorantMatchService(ValorantMatchRepository repo) {
        this.repo = repo;
    }

    /**
     * Get all matches.
     *
     * @return 200 with the list of matches, or 204 if there are none
     * @author Prabin Bhomjan
     * @since 20261204
     */
    @GetMapping
    public ResponseEntity<List<ValorantMatch>> getAll() {

        Iterable<ValorantMatch> matchesIterable = repo.findAll();
        List<ValorantMatch> matches = new ArrayList<>();
        matchesIterable.forEach(matches::add);

        if (matches.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(matches);
    }

    /**
     * Get one match by id.
     *
     * @param id id of the match
     * @return 200 with the match, or 404 if not found
     * @author Prabin Bhomjan
     * @since 20261204
     */
    @GetMapping("/{id}")
    public ResponseEntity<ValorantMatch> getById(@PathVariable Integer id) {

        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Delete one match by id.
     *
     * @param id id of the match
     * @return 204 if deleted, or 404 if not found
     * @author Prabin Bhomjan
     * @since 20261204
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {

        return repo.findById(id)
                .map(entity -> {
                    repo.delete(entity);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Add a new match. The match is checked against the entity validation
     * rules and the business rules before it is saved.
     *
     * @param obj           match sent in the request body
     * @param bindingResult result of the entity validation
     * @return 201 with the saved match, or 400 with the list of errors
     * @author Prabin Bhomjan
     * @since 20261204
     */
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody ValorantMatch obj, BindingResult bindingResult) {

        //Collect all the problems with the match in one list.
        List<String> errors = new ArrayList<>();
        for (FieldError error : bindingResult.getFieldErrors()) {
            errors.add(error.getField() + ": " + error.getDefaultMessage());
        }
        errors.addAll(ValorantMatchValidationBO.validateMatch(obj));

        //If there is any problem, send 400 and do not save.
        if (!errors.isEmpty()) {
            return ResponseEntity.badRequest().body(errors);
        }

        ValorantMatch saved = repo.save(obj);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    /**
     * Update an existing match. The match is checked against the entity
     * validation rules and the business rules before it is saved.
     *
     * @param id            id of the match to update
     * @param obj           match sent in the request body
     * @param bindingResult result of the entity validation
     * @return 200 with the saved match, 400 with the list of errors, or 404
     * if the match is not found
     * @author Prabin Bhomjan
     * @since 20261204
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable Integer id,
            @Valid @RequestBody ValorantMatch obj,
            BindingResult bindingResult) {

        //If there is no match with this id, there is nothing to update.
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        //Collect all the problems with the match in one list.
        List<String> errors = new ArrayList<>();
        for (FieldError error : bindingResult.getFieldErrors()) {
            errors.add(error.getField() + ": " + error.getDefaultMessage());
        }
        errors.addAll(ValorantMatchValidationBO.validateMatch(obj));

        //If there is any problem, send 400 and do not save.
        if (!errors.isEmpty()) {
            return ResponseEntity.badRequest().body(errors);
        }

        //Use the id from the address so the existing match is updated.
        obj.setMatchId(id);
        return ResponseEntity.ok(repo.save(obj));
    }
}