package ca.hccis.valorant.rest;

import ca.hccis.valorant.bo.ValorantMatchValidationBO;
import ca.hccis.valorant.jpa.entity.ValorantMatch;
import ca.hccis.valorant.repositories.ValorantMatchRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.webmvc.error.DefaultErrorAttributes;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Service class for accessing Valorant matches using REST.
 *
 * @author Prabin Bhomjan
 * @since 20260928
 */
@RestController
@RequestMapping("/api/ValorantMatchService/v1/matches")
public class ValorantMatchService {

    private final ValorantMatchRepository repo;
   // private final DefaultErrorAttributes errorAttributes;

    @Autowired
    public ValorantMatchService(ValorantMatchRepository repo) {
        this.repo = repo;
    }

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

    @GetMapping("/{id}")
    public ResponseEntity<ValorantMatch> getById(@PathVariable Integer id) {

        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {

        return repo.findById(id)
                .map(entity -> {
                    repo.delete(entity);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody ValorantMatch obj , BindingResult bindingResult) {
        List<String>errors = new ArrayList<>();
        for (FieldError error : bindingResult.getFieldErrors()){
            errors.add(error.getField() + ": " + error.getDefaultMessage());
        }
        errors.addAll(ValorantMatchValidationBO.validateKastRounds(obj));

        if (!errors.isEmpty()){
            return ResponseEntity.badRequest().body(errors);
        }
        ValorantMatch saved = repo.save(obj);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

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
        errors.addAll(ValorantMatchValidationBO.validateKastRounds(obj));

        //If there is any problem, send 400 and do not save.
        if (!errors.isEmpty()) {
            return ResponseEntity.badRequest().body(errors);
        }

        //Use the id from the address so the existing match is updated.
        obj.setMatchId(id);
        return ResponseEntity.ok(repo.save(obj));
    }
}
