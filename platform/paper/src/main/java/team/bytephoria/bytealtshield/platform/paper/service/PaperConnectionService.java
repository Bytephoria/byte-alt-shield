
package team.bytephoria.bytealtshield.platform.paper.service;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import team.bytephoria.bytealtshield.api.ConnectionService;

import java.util.Objects;
import java.util.Set;
import java.util.UUID;

public final class PaperConnectionService {

    public static final String DEFAULT_SERVER_NAME = "here";

    private final ConnectionService delegate;
    public PaperConnectionService(final @NotNull ConnectionService delegate) {
        this.delegate = delegate;
    }
    
    public @NotNull @Unmodifiable Set<UUID> getUserConnections(
            final @NotNull Player player
    ) {
        return this.delegate.getUserConnections(
                DEFAULT_SERVER_NAME,
                player.getUniqueId(),
                Objects.requireNonNull(player.getAddress())
        );
    }
    
    public int countUserConnections(
            final @NotNull Player player
    ) {
        return this.delegate.countUserConnections(
                DEFAULT_SERVER_NAME,
                player.getUniqueId(),
                Objects.requireNonNull(player.getAddress())
        );
    }
    
    public @NotNull @Unmodifiable Set<UUID> registerUserConnection(
            final @NotNull Player player
    ) {
        return this.delegate.registerUserConnection(
                DEFAULT_SERVER_NAME,
                player.getUniqueId(),
                Objects.requireNonNull(player.getAddress())
        );
    }
    
    public boolean removeUserConnection(
            final @NotNull Player player
    ) {
        return this.delegate.removeUserConnection(
                DEFAULT_SERVER_NAME,
                player.getUniqueId(),
                Objects.requireNonNull(player.getAddress())
        );
    }
    
    public @NotNull Set<UUID> removeUserConnections(
            final @NotNull Player player
    ) {
        return this.delegate.removeUserConnections(
                DEFAULT_SERVER_NAME,
                player.getUniqueId(),
                Objects.requireNonNull(player.getAddress())
        );
    }
}
