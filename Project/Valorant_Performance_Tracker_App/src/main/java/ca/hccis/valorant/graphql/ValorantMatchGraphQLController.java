package ca.hccis.valorant.graphql;

import ca.hccis.valorant.jpa.entity.ValorantMatch;
import ca.hccis.valorant.repositories.ValorantMatchRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * GraphQL controller for Valorant matches. Provides queries to get the
 * matches and mutations to create, update and delete a match. The schema is
 * defined in resources/graphql/valorantMatch.graphqls and the endpoint is
 * POST /graphql.
 *
 * @author Prabin Bhomjan
 * @since 20261120
 */
@Controller
public class ValorantMatchGraphQLController {

    private final ValorantMatchRepository repo;

    /**
     * Constructor. Spring passes in the repository used to access the
     * valorant_match table.
     *
     * @param repo the Valorant match repository
     * @author Prabin Bhomjan
     * @since 20261120
     */
    public ValorantMatchGraphQLController(ValorantMatchRepository repo) {
        this.repo = repo;
    }

    /**
     * Query to get all of the matches.
     *
     * @return list of all matches
     * @author Prabin Bhomjan
     * @since 20261120
     */
    @QueryMapping
    public List<ValorantMatch> matches() {
        List<ValorantMatch> all = new ArrayList<>();
        repo.findAll().forEach(all::add);
        return all;
    }

    /**
     * Query to get one match by its id.
     *
     * @param id id of the match
     * @return the match, or null if it is not found
     * @author Prabin Bhomjan
     * @since 20261120
     */
    @QueryMapping
    public ValorantMatch matchById(@Argument Integer id) {
        Optional<ValorantMatch> opt = repo.findById(id);
        return opt.orElse(null);
    }

    /**
     * Query to find the matches where the player name contains the text
     * passed in.
     *
     * @param name text to search for in the player name
     * @return list of matching matches
     * @author Prabin Bhomjan
     * @since 20261120
     */
    @QueryMapping
    public List<ValorantMatch> findByPlayer(@Argument String name) {
        return repo.findByPlayerNameContaining(name);
    }

    /**
     * Mutation to create a new match.
     *
     * @param input the values for the new match
     * @return the saved match, including its new id
     * @author Prabin Bhomjan
     * @since 20261120
     */
    @MutationMapping
    public ValorantMatch createMatch(@Argument ValorantMatchInput input) {
        return repo.save(input.toEntity());
    }

    /**
     * Mutation to update an existing match.
     *
     * @param id    id of the match to update
     * @param input the new values for the match
     * @return the updated match
     * @author Prabin Bhomjan
     * @since 20261120
     */
    @MutationMapping
    public ValorantMatch updateMatch(@Argument Integer id, @Argument ValorantMatchInput input) {
        ValorantMatch entity = input.toEntity();
        entity.setMatchId(id);
        return repo.save(entity);
    }

    /**
     * Mutation to delete a match.
     *
     * @param id id of the match to delete
     * @return true if the match was deleted, false if it was not found
     * @author Prabin Bhomjan
     * @since 20261120
     */
    @MutationMapping
    public Boolean deleteMatch(@Argument Integer id) {
        if (!repo.existsById(id)) {
            return false;
        }
        repo.deleteById(id);
        return true;
    }
}