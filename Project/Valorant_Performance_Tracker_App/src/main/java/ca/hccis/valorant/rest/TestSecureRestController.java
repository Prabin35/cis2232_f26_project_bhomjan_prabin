package ca.hccis.valorant.rest;

import ca.hccis.valorant.jpa.entity.ValorantMatch;
import ca.hccis.valorant.repositories.ValorantMatchRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * REST services secured with OAuth. A valid Google token must be sent in the
 * Authorization header (Bearer token), otherwise a 401 is returned.
 *
 * @author Prabin Bhomjan
 * @since 20261204
 */
@RestController
@RequestMapping("/apisecure/v1")
public class TestSecureRestController {

    private final ValorantMatchRepository repo;

    public TestSecureRestController(ValorantMatchRepository repo) {
        this.repo = repo;
    }

    /**
     * Return the details of the logged in Google user.
     *
     * @param jwt the verified Google token
     * @return user details from the token
     */
    @GetMapping("/user-profile")
    @PreAuthorize("@securityHelper.hasAllowedEmail(authentication.principal)")
    public Map<String, Object> getUserProfile(@AuthenticationPrincipal Jwt jwt) {
        // Pull standard user traits out of the verified claims payload
        String googleId = jwt.getSubject();
        String email = jwt.getClaimAsString("email");
        String name = jwt.getClaimAsString("name");
        String picture = jwt.getClaimAsString("picture");

        return Map.of(
                "status", "Authenticated via Google!",
                "googleId", googleId,
                "email", email,
                "name", name,
                "avatar", picture
        );
    }

    /**
     * Secured service to get all Valorant matches. A valid Google token is
     * required, otherwise a 401 is returned.
     *
     * @return 200 with the list of matches
     * @author Prabin Bhomjan
     * @since 20261204
     */
    @GetMapping("/matches")
    @PreAuthorize("@securityHelper.hasAllowedEmail(authentication.principal)")
    public ResponseEntity<List<ValorantMatch>> getAllSecure() {
        List<ValorantMatch> matches = new ArrayList<>();
        repo.findAll().forEach(matches::add);
        return ResponseEntity.ok(matches);
    }
}