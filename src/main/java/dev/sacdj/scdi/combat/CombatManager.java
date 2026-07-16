package dev.sacdj.scdi.combat;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Formatting;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * First-pass combat tagging: a PvP hit tags both players for
 * {@link #DURATION_MS}, disabling firework rocket use while tagged.
 * Deliberately minimal for now - full item-disguise/restore parity with
 * the datapack/plugin versions is a follow-up, not yet implemented here.
 */
public final class CombatManager {

    private static final long DURATION_MS = 10_000;

    private final Map<UUID, Long> taggedUntil = new ConcurrentHashMap<>();

    public void register() {
        ServerLivingEntityEvents.AFTER_DAMAGE.register((entity, source, baseDamageTaken, damageTaken, blocked) -> {
            if (!(entity instanceof ServerPlayerEntity victim)) {
                return;
            }
            if (!(source.getAttacker() instanceof ServerPlayerEntity attacker)) {
                return;
            }
            tag(victim);
            tag(attacker);
        });

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            long now = System.currentTimeMillis();
            taggedUntil.entrySet().removeIf(entry -> entry.getValue() <= now);
        });

        UseItemCallback.EVENT.register((player, world, hand) -> {
            if (world.isClient()) {
                return ActionResult.PASS;
            }
            if (!(player instanceof ServerPlayerEntity serverPlayer) || !isTagged(serverPlayer)) {
                return ActionResult.PASS;
            }
            if (player.getStackInHand(hand).isOf(Items.FIREWORK_ROCKET)) {
                serverPlayer.sendMessage(
                        Text.literal("Fireworks are disabled while in combat!").formatted(Formatting.RED), true);
                return ActionResult.FAIL;
            }
            return ActionResult.PASS;
        });
    }

    public void tag(ServerPlayerEntity player) {
        boolean wasTagged = isTagged(player);
        taggedUntil.put(player.getUuid(), System.currentTimeMillis() + DURATION_MS);
        if (!wasTagged) {
            player.sendMessage(
                    Text.literal("In Combat!").formatted(Formatting.RED, Formatting.BOLD), false);
        }
    }

    public boolean isTagged(ServerPlayerEntity player) {
        Long until = taggedUntil.get(player.getUuid());
        return until != null && until > System.currentTimeMillis();
    }
}
