package ca.hccis.valorant.bo;

import ca.hccis.valorant.entity.api.Agent;
import ca.hccis.valorant.entity.api.ShotsToKillRow;
import ca.hccis.valorant.entity.api.Weapon;
import ca.hccis.valorant.util.TextUtility;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the json parsing and calculations using a small sample of the json
 * the Valorant API returns (so the tests do not need the internet).
 *
 * @author Prabin Bhomjan
 * @since 20261206
 */
class ValorantApiBOTest {

    private static final String AGENTS_JSON = """
            {"status":200,"data":[
              {"uuid":"a1","displayName":"Sage","developerName":"Thorne",
               "isPlayableCharacter":true,"isBaseContent":true,
               "backgroundGradientColors":["5cffd6ff","1a2e2aff"],
               "role":{"uuid":"r1","displayName":"Sentinel","description":"Defensive experts."},
               "abilities":[
                 {"slot":"Ability1","displayName":"Slow Orb","description":"EQUIP a <whitebold>slowing orb</>.\\r\\nFIRE to throw."},
                 {"slot":"Ultimate","displayName":"Resurrection","description":"Revive an ally."}]},
              {"uuid":"a2","displayName":"Jett","developerName":"Wushu",
               "role":{"uuid":"r2","displayName":"Duelist","description":"Self-sufficient fraggers."},
               "abilities":[]}
            ]}""";

    private static final String WEAPONS_JSON = """
            {"status":200,"data":[
              {"uuid":"w1","displayName":"Vandal","category":"EEquippableCategory::Rifle",
               "weaponStats":{"fireRate":9.75,"magazineSize":25,"shotgunPelletCount":1,
                 "wallPenetration":"EWallPenetrationDisplayType::Medium",
                 "adsStats":{"zoomMultiplier":1.25,"fireRate":8.775,"burstCount":1},
                 "damageRanges":[{"rangeStartMeters":0,"rangeEndMeters":50,
                   "headDamage":160,"bodyDamage":40,"legDamage":34}]},
               "shopData":{"cost":2900,"category":"Rifles","categoryText":"Assault Rifles",
                 "gridPosition":{"row":2,"column":3}},
               "skins":[
                 {"displayName":"Standard Vandal","chromas":[{"uuid":"c1"}],"levels":[{"uuid":"l1"}]},
                 {"displayName":"Prime Vandal","chromas":[{"uuid":"c2"},{"uuid":"c3"}],
                  "levels":[{"uuid":"l2"},{"uuid":"l3"},{"uuid":"l4"}]}]},
              {"uuid":"w2","displayName":"Melee","category":"EEquippableCategory::Melee",
               "weaponStats":null,"shopData":null,"skins":[]}
            ]}""";

    @Test
    void parseAgents_readsNestedRoleAndAbilities() {

        ArrayList<Agent> agents = ValorantApiBO.parseAgents(AGENTS_JSON);

        assertEquals(2, agents.size());
        // sorted by name
        assertEquals("Jett", agents.get(0).getDisplayName());

        Agent sage = agents.get(1);
        assertEquals("Sentinel", sage.getRole().getDisplayName());
        assertEquals(2, sage.getAbilities().size());
        assertEquals("Ultimate", sage.getAbilities().get(1).getSlot());
        assertEquals(2, sage.getBackgroundGradientColors().size());
        assertTrue(sage.isBaseContent());
    }

    @Test
    void parseWeapons_readsStatsShopAndSkins() {

        ArrayList<Weapon> weapons = ValorantApiBO.parseWeapons(WEAPONS_JSON);
        Weapon vandal = weapons.get(0);

        assertEquals(2900, vandal.getCost());
        assertEquals(3, vandal.getShopData().getGridPosition().getColumn());
        assertEquals(1.25, vandal.getWeaponStats().getAdsStats().getZoomMultiplier());
        assertEquals(160, vandal.getWeaponStats().getDamageRanges().get(0).getHeadDamage());
        assertEquals(1, vandal.getRealSkinCount());
        assertEquals(3, vandal.getTotalChromas());
        assertEquals("Prime Vandal", vandal.getMostUpgradedSkin().getDisplayName());
    }

    @Test
    void parse_badOrEmptyJson_returnsEmptyList() {

        assertTrue(ValorantApiBO.parseAgents(null).isEmpty());
        assertTrue(ValorantApiBO.parseAgents("not json").isEmpty());
        assertTrue(ValorantApiBO.parseWeapons("").isEmpty());
    }

    @Test
    void findAgent_ignoresCaseAndMatchesStartOfName() {

        ArrayList<Agent> agents = ValorantApiBO.parseAgents(AGENTS_JSON);

        assertEquals("Sage", ValorantApiBO.findAgent(agents, "SAGE").getDisplayName());
        assertEquals("Jett", ValorantApiBO.findAgent(agents, "je").getDisplayName());
        assertNull(ValorantApiBO.findAgent(agents, "Omen"));
    }

    @Test
    void getAgentsByRole_filtersByRoleName() {

        ArrayList<Agent> agents = ValorantApiBO.parseAgents(AGENTS_JSON);

        assertEquals(1, ValorantApiBO.getAgentsByRole(agents, "duelist").size());
        assertEquals(2, ValorantApiBO.getRoleNames(agents).size());
    }

    @Test
    void sortByCost_putsFreeWeaponFirst() {

        ArrayList<Weapon> sorted = ValorantApiBO.sortByCost(ValorantApiBO.parseWeapons(WEAPONS_JSON));

        assertEquals("Melee", sorted.get(0).getDisplayName());
        assertEquals("Vandal", sorted.get(1).getDisplayName());
    }

    @Test
    void calculateShotsToKill_vandal() {

        assertEquals(1, ValorantApiBO.calculateShotsToKill(160)); // headshot
        assertEquals(4, ValorantApiBO.calculateShotsToKill(40));  // body
        assertEquals(5, ValorantApiBO.calculateShotsToKill(34));  // legs
        assertEquals(0, ValorantApiBO.calculateShotsToKill(0));
    }

    @Test
    void calculateBodyDps_vandalAndMelee() {

        ArrayList<Weapon> weapons = ValorantApiBO.parseWeapons(WEAPONS_JSON);

        assertEquals(390.0, ValorantApiBO.calculateBodyDps(weapons.get(0)), 0.001);
        assertEquals(0, ValorantApiBO.calculateBodyDps(weapons.get(1)));
    }

    @Test
    void textUtility_cleansMarkupAndEnums() {

        assertEquals("EQUIP a slowing orb. FIRE to throw.",
                TextUtility.cleanText("EQUIP a <whitebold>slowing orb</>.\r\nFIRE to throw."));
        assertEquals("Rifle", TextUtility.formatEnum("EEquippableCategory::Rifle"));
        assertEquals("Semi Automatic", TextUtility.formatEnum("EWeaponFireModeDisplayType::SemiAutomatic"));
        assertEquals("None", TextUtility.formatEnum(null));
    }

    @Test
    void getShotsToKill_vandalAndMelee() {

        ArrayList<Weapon> weapons = ValorantApiBO.parseWeapons(WEAPONS_JSON);
        ArrayList<ShotsToKillRow> rows = ValorantApiBO.getShotsToKill(weapons.get(0));

        assertEquals(1, rows.size());
        assertEquals("0 - 50 m", rows.get(0).getRange());
        assertEquals(1, rows.get(0).getHead());
        assertEquals(4, rows.get(0).getBody());
        assertTrue(ValorantApiBO.getShotsToKill(weapons.get(1)).isEmpty());
    }
}