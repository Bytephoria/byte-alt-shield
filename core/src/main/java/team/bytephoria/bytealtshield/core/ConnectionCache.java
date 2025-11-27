
package team.bytephoria.bytealtshield.core;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class ConnectionCache {

    private final Map<String, Map<String, Set<UUID>>> connections = new ConcurrentHashMap<>();

    public boolean hasServer(final String serverName) {
        return this.connections.containsKey(serverName);
    }

    public Map<String, Set<UUID>> getServerConnections(final String serverName) {
        return this.connections.get(serverName);
    }

    public void registerServer(final String serverName) {
        this.connections.putIfAbsent(serverName, new HashMap<>());
    }

    public Map<String, Set<UUID>> removeServer(final String serverName) {
        return this.connections.remove(serverName);
    }

    public void clear() {
        this.connections.clear();
    }
}
