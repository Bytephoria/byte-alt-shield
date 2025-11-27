
package team.bytephoria.bytealtshield.platform.velocity.service;

import com.velocitypowered.api.proxy.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import team.bytephoria.bytealtshield.api.ConnectionService;

import java.util.Set;
import java.util.UUID;

public final class VelocityConnectionService {
    
    private final ConnectionService delegate;
    public VelocityConnectionService(final @NotNull ConnectionService delegate) {
        this.delegate = delegate;
    }
    
    public boolean isServerRegistered(final @NotNull String serverName) {
        return this.delegate.isServerRegistered(serverName);
    }
    
    public @NotNull @Unmodifiable Set<UUID> getUserConnections(
            final @NotNull String serverName,
            final @NotNull Player player
    ) {
        return this.delegate.getUserConnections(
            serverName,
            player.getUniqueId(),
            player.getRemoteAddress()
        );
    }
    
    public int countUserConnections(
            final @NotNull String serverName,
            final @NotNull Player player
    ) {
        return this.delegate.countUserConnections(
            serverName,
            player.getUniqueId(),
            player.getRemoteAddress()
        );
    }
    
    public @NotNull @Unmodifiable Set<UUID> registerUserConnection(
            final @NotNull String serverName,
            final @NotNull Player player
    ) {
        return this.delegate.registerUserConnection(
            serverName,
            player.getUniqueId(),
            player.getRemoteAddress()
        );
    }
    
    public boolean removeUserConnection(
            final @NotNull String serverName,
            final @NotNull Player player
    ) {
        return this.delegate.removeUserConnection(
            serverName,
            player.getUniqueId(),
            player.getRemoteAddress()
        );
    }
    
    public @NotNull Set<UUID> removeUserConnections(
            final @NotNull String serverName,
            final @NotNull Player player
    ) {
        return this.delegate.removeUserConnections(
            serverName,
            player.getUniqueId(),
            player.getRemoteAddress()
        );
    }
}
