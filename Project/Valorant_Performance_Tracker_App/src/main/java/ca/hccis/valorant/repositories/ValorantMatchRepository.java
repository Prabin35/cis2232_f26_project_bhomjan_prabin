package ca.hccis.valorant.repositories;

import ca.hccis.valorant.jpa.entity.ValorantMatch;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for Valorant matches. Spring Data JPA builds the queries from the
 * method names.
 *
 * @author Prabin Bhomjan
 * @since 20260928
 */
@Repository
public interface ValorantMatchRepository extends CrudRepository<ValorantMatch, Integer> {

    /**
     * Use Spring Data JPA functionality to find the matches whose player name
     * contains the string passed in.
     *
     * @param name The name to find
     * @return The list of matches
     * @author Prabin Bhomjan
     * @since 20260928
     */
    List<ValorantMatch> findByPlayerNameContaining(String name);

    /**
     * Use Spring Data JPA functionality to find the matches played with an
     * agent whose name contains the string passed in.
     *
     * @param agent The agent name (or part of it) to find
     * @return The list of matches
     * @author Prabin Bhomjan
     * @since 20261210
     */
    List<ValorantMatch> findByAgentContaining(String agent);
}