package team.bytephoria.bytealtshield.platform.paper.listeners;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerKickEvent;
import org.jetbrains.annotations.NotNull;
import team.bytephoria.bytealtshield.platform.paper.FeaturePermission;
import team.bytephoria.bytealtshield.platform.paper.PaperPlugin;
import team.bytephoria.bytealtshield.platform.paper.service.PaperConnectionService;

import java.util.Set;
import java.util.UUID;

public final class PlayerJoinListener implements Listener {

    private final PaperPlugin paperPlugin;
    public PlayerJoinListener(final @NotNull PaperPlugin paperPlugin) {
        this.paperPlugin = paperPlugin;
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onAsyncPlayerPreLoginEvent(final @NotNull PlayerJoinEvent joinEvent) {
        final Player player = joinEvent.getPlayer();
        if (player.hasPermission(FeaturePermission.CHECK_BYPASS)) {
            return;
        }

        final PaperConnectionService paperConnectionService = this.paperPlugin.paperConnectionService();
        final Set<UUID> userConnections = paperConnectionService.getUserConnections(player);
        if (userConnections.size() >= this.paperPlugin.configuration().settings().globalLimit()) {
            final String playerReachedLimit = this.paperPlugin.messageConfiguration()
                    .node("player-reached-limit")
                    .getString("");

            final Component kickMessage = this.paperPlugin.componentSerializerAdapter().deserialize(playerReachedLimit);

            player.kick(kickMessage, PlayerKickEvent.Cause.DUPLICATE_LOGIN);
            return;
        }

        paperConnectionService.registerUserConnection(player);
    }

}
