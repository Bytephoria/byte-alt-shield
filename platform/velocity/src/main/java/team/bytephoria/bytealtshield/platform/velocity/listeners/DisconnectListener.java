
package team.bytephoria.bytealtshield.platform.velocity.listeners;

import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.DisconnectEvent;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ServerConnection;
import org.jetbrains.annotations.NotNull;
import team.bytephoria.bytealtshield.platform.velocity.VelocityPlugin;

import java.util.Optional;

public final class DisconnectListener {

    private final VelocityPlugin velocityPlugin;
    public DisconnectListener(final @NotNull VelocityPlugin velocityPlugin) {
        this.velocityPlugin = velocityPlugin;
    }

    @Subscribe
    public void onDisconnectEvent(final @NotNull DisconnectEvent disconnectEvent) {
        final Player player = disconnectEvent.getPlayer();
        final Optional<ServerConnection> optionalServerConnection = player.getCurrentServer();
        if (optionalServerConnection.isEmpty()) {
            return;
        }

        final ServerConnection serverConnection = optionalServerConnection.get();
        final String currentServerName = serverConnection.getServerInfo().getName();
        this.velocityPlugin.velocityConnectionService().removeUserConnection(currentServerName, player);
    }

}
