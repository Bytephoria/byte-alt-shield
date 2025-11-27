package team.bytephoria.bytealtshield.platform.velocity.listeners;

import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.player.ServerPreConnectEvent;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import team.bytephoria.bytealtshield.platform.velocity.FeaturePermission;
import team.bytephoria.bytealtshield.platform.velocity.VelocityPlugin;
import team.bytephoria.bytealtshield.platform.velocity.service.VelocityConnectionService;

import java.util.Set;
import java.util.UUID;

public final class ServerPreConnectListener {

    private final VelocityPlugin velocityPlugin;
    public ServerPreConnectListener(final @NotNull VelocityPlugin velocityPlugin) {
        this.velocityPlugin = velocityPlugin;
    }

    @Subscribe
    public void onServerPreConnectEvent(final @NotNull ServerPreConnectEvent connectEvent) {
        if (!connectEvent.getResult().isAllowed()) {
            return;
        }

        final Player player = connectEvent.getPlayer();
        if (player.hasPermission(FeaturePermission.CHECK_BYPASS)) {
            return;
        }

        final VelocityConnectionService velocityConnectionService = this.velocityPlugin.velocityConnectionService();
        final RegisteredServer previousServer = connectEvent.getPreviousServer();
        final RegisteredServer originalServer = connectEvent.getOriginalServer();

        if (previousServer != null) {
            velocityConnectionService.removeUserConnections(
                    previousServer.getServerInfo().getName(),
                    player
            );
        }

        final String originalServerName = originalServer.getServerInfo().getName();
        if (velocityConnectionService.isServerRegistered(originalServerName)) {
            final Set<UUID> userConnections = velocityConnectionService.getUserConnections(originalServerName, player);
            if (userConnections.size() >= this.velocityPlugin.configuration().settings().globalLimit()) {

                final String playerReachedLimit = this.velocityPlugin.messageConfiguration()
                        .node("player-reached-limit")
                        .getString("");

                final Component kickMessage = this.velocityPlugin.componentSerializerAdapter().deserialize(playerReachedLimit);

                player.sendMessage(kickMessage);
                connectEvent.setResult(ServerPreConnectEvent.ServerResult.denied());
                return;
            }

            velocityConnectionService.registerUserConnection(originalServerName, player);
        }
    }
}
