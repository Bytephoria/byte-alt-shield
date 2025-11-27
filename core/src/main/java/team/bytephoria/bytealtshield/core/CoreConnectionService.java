
package team.bytephoria.bytealtshield.core;

import org.jetbrains.annotations.NotNull;
import team.bytephoria.bytealtshield.api.ConnectionService;

import java.net.InetSocketAddress;
import java.util.*;

public final class CoreConnectionService implements ConnectionService {
    
    private final ConnectionCache connectionCache;
    public CoreConnectionService() {
        this.connectionCache = new ConnectionCache();
    }
    
    @Override
    public boolean isServerRegistered(final @NotNull String serverName) {
        return this.connectionCache.hasServer(serverName);
    }
    
    @Override
    public void registerServer(final @NotNull String serverName) {
        this.connectionCache.registerServer(serverName);
    }
    
    @Override
    public @NotNull Set<UUID> getUserConnections(
            final @NotNull String serverName,
            final @NotNull UUID userId,
            final @NotNull InetSocketAddress address
    ) {
        final Map<String, Set<UUID>> serverConnections = this.connectionCache.getServerConnections(serverName);
        if (serverConnections == null) {
            return Collections.emptySet();
        }
        
        final String hostString = address.getHostString();
        return Collections.unmodifiableSet(
            serverConnections.getOrDefault(hostString, Collections.emptySet())
        );
    }
    
    @Override
    public int countUserConnections(
            final @NotNull String serverName,
            final @NotNull UUID userId,
            final @NotNull InetSocketAddress address
    ) {
        return this.getUserConnections(serverName, userId, address).size();
    }
    
    @Override
    public @NotNull Set<UUID> registerUserConnection(
            final @NotNull String serverName,
            final @NotNull UUID userId,
            final @NotNull InetSocketAddress address
    ) {
        final Map<String, Set<UUID>> serverConnections = this.connectionCache.getServerConnections(serverName);
        if (serverConnections == null) {
            return Collections.emptySet();
        }
        
        final String hostString = address.getHostString();
        final Set<UUID> userConnections = serverConnections.computeIfAbsent(
            hostString,
            ignored -> new HashSet<>()
        );
        
        userConnections.add(userId);
        return Collections.unmodifiableSet(userConnections);
    }
    
    @Override
    public @NotNull Set<UUID> removeUserConnections(
            final @NotNull String serverName,
            final @NotNull UUID userId,
            final @NotNull InetSocketAddress address
    ) {
        final Map<String, Set<UUID>> serverConnections = this.connectionCache.getServerConnections(serverName);
        if (serverConnections == null) {
            return Collections.emptySet();
        }
        
        final String hostString = address.getHostString();
        final Set<UUID> removed = serverConnections.remove(hostString);
        return removed != null ? removed : Collections.emptySet();
    }
    
    @Override
    public boolean removeUserConnection(
            final @NotNull String serverName,
            final @NotNull UUID userId,
            final @NotNull InetSocketAddress address
    ) {
        final Map<String, Set<UUID>> serverConnections = this.connectionCache.getServerConnections(serverName);
        if (serverConnections == null) {
            return false;
        }
        
        final String hostString = address.getHostString();
        final Set<UUID> userConnections = serverConnections.get(hostString);
        if (userConnections == null) {
            return false;
        }
        
        final boolean removed = userConnections.remove(userId);
        if (userConnections.isEmpty()) {
            serverConnections.remove(hostString);
        }
        
        return removed;
    }
    
    @Override
    public void clear() {
        this.connectionCache.clear();
    }
}
