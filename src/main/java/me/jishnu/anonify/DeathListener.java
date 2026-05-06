package me.jishnu.anonify;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import io.papermc.paper.event.entity.TameableDeathMessageEvent;

/**
 * Listens for death events and suppresses the killer's name
 * if the killer is currently under the Invisibility potion effect.
 */
public final class DeathListener implements Listener {

    private final Anonify plugin;

    public DeathListener(Anonify plugin) {
        this.plugin = plugin;
    }

    // ── Player death ───────────────────────────────────────────────────────

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerDeath(final PlayerDeathEvent event) {
        Player victim = event.getEntity();
        Player killer = victim.getKiller();
        
        if (killer == null && event.deathMessage() != null) {
            String plainMsg = net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer.plainText().serialize(event.deathMessage());
            for (Player p : org.bukkit.Bukkit.getOnlinePlayers()) {
                if (p.isInvisible() && p != victim && plainMsg.contains(p.getName())) {
                    killer = p;
                    break;
                }
            }
        }

        boolean hideVictim = plugin.getConfig().getBoolean("hide-invisible-victims", false) && victim.isInvisible();
        boolean hideKiller = killer != null && killer.isInvisible();

        if (!hideVictim && !hideKiller)
            return;

        // Rebuild from flat text to eradicate vanilla hover/click events
        if (event.deathMessage() != null) {
            String plainMsg = net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer.plainText().serialize(event.deathMessage());
            Component newMsg = Component.text(plainMsg);

            if (hideKiller) {
                final String kName = killer.getName();
                newMsg = newMsg.replaceText(b -> b.matchLiteral(kName)
                    .replacement(Component.text(kName, NamedTextColor.WHITE, TextDecoration.OBFUSCATED)));
            }

            if (hideVictim) {
                final String vName = victim.getName();
                newMsg = newMsg.replaceText(b -> b.matchLiteral(vName)
                    .replacement(Component.text(vName, NamedTextColor.WHITE, TextDecoration.OBFUSCATED)));
            }

            event.deathMessage(newMsg);
        }
    }

    // ── Tamed-animal death (dog, cat, parrot, …) ──────────────────────────
    // Paper provides TameableDeathMessageEvent specifically to modify or cancel
    // the system message sent to the pet owner.
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onTameableDeathMessage(final TameableDeathMessageEvent event) {
        LivingEntity victim = event.getEntity();
        Player killer = victim.getKiller();
        
        if (killer == null && event.deathMessage() != null) {
            String plainMsg = net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer.plainText().serialize(event.deathMessage());
            for (Player p : org.bukkit.Bukkit.getOnlinePlayers()) {
                if (p.isInvisible() && plainMsg.contains(p.getName())) {
                    killer = p;
                    break;
                }
            }
        }

        boolean hideVictim = plugin.getConfig().getBoolean("hide-invisible-victims", false) && victim.isInvisible();
        boolean hideKiller = killer != null && killer.isInvisible();

        if (!hideVictim && !hideKiller)
            return;

        // Rebuild from flat text to eradicate vanilla hover/click events
        if (event.deathMessage() != null) {
            String plainMsg = net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer.plainText().serialize(event.deathMessage());
            Component newMsg = Component.text(plainMsg);

            if (hideKiller) {
                final String kName = killer.getName();
                newMsg = newMsg.replaceText(b -> b.matchLiteral(kName)
                    .replacement(Component.text(kName, NamedTextColor.WHITE, TextDecoration.OBFUSCATED)));
            }

            if (hideVictim) {
                final String vName = victim.getName() != null ? victim.getName() : victim.getType().name().toLowerCase();
                newMsg = newMsg.replaceText(b -> b.matchLiteral(vName)
                    .replacement(Component.text(vName, NamedTextColor.WHITE, TextDecoration.OBFUSCATED)));
            }

            event.deathMessage(newMsg);
        }
    }
}
