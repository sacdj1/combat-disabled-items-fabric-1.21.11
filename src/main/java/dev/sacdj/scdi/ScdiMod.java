package dev.sacdj.scdi;

import dev.sacdj.scdi.combat.CombatManager;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ScdiMod implements ModInitializer {

    public static final String MOD_ID = "scdi";
    public static final Logger LOGGER = LoggerFactory.getLogger("CombatDisabledItems");

    private static CombatManager combatManager;

    @Override
    public void onInitialize() {
        combatManager = new CombatManager();
        combatManager.register();
        LOGGER.info("Combat Disabled Items (Fabric 1.21.11) loaded.");
    }

    public static CombatManager combatManager() {
        return combatManager;
    }
}
