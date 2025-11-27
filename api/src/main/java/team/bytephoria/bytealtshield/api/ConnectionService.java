
package team.bytephoria.bytealtshield.api;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;

import java.net.InetSocketAddress;
import java.util.Set;
import java.util.UUID;

public interface ConnectionService {

    /**
     * Checks if a server is registered for connection tracking.
     *
     * @param serverName the name of the server
     * @return true if the server is registered
     */
    boolean isServerRegistered(final @NotNull String serverName);

    /**
     * Registers a server for connection tracking.
     *
     * @param serverName the name of the server to register
     */
    void registerServer(final @NotNull String serverName);

    /**
     * Gets all user IDs connected from the same IP address.
     *
     * @param serverName the name of the server
     * @param userId     the user's unique identifier
     * @param address    the IP address to check
     * @return an unmodifiable set of user IDs from the same IP
     */
    @NotNull
    @Unmodifiable
    Set<UUID> getUserConnections(
            final @NotNull String serverName,
            final @NotNull UUID userId,
            final @NotNull InetSocketAddress address
    );

    /**
     * Counts the number of connections from the same IP address.
     *
     * @param serverName the name of the server
     * @param userId     the user's unique identifier
     * @param address    the IP address to check
     * @return the number of connections
     */
    int countUserConnections(
            final @NotNull String serverName,
            final @NotNull UUID userId,
            final @NotNull InetSocketAddress address
    );

    /**
     * Registers a new user connection.
     *
     * @param serverName the name of the server
     * @param userId     the user's unique identifier
     * @param address    the IP address of the connection
     * @return an unmodifiable set of all connections from the same IP after registration
     */
    @NotNull
    @Unmodifiable
    Set<UUID> registerUserConnection(
            final @NotNull String serverName,
            final @NotNull UUID userId,
            final @NotNull InetSocketAddress address
    );

    /**
     * Removes all connections for a user from a specific IP.
     *
     * @param serverName the name of the server
     * @param userId     the user's unique identifier
     * @param address    the IP address
     * @return the set of removed user IDs
     */
    @NotNull
    Set<UUID> removeUserConnections(
            final @NotNull String serverName,
            final @NotNull UUID userId,
            final @NotNull InetSocketAddress address
    );

    /**
     * Removes a single user connection.
     *
     * @param serverName the name of the server
     * @param userId     the user's unique identifier
     * @param address    the IP address
     * @return true if the connection was removed
     */
    boolean removeUserConnection(
            final @NotNull String serverName,
            final @NotNull UUID userId,
            final @NotNull InetSocketAddress address
    );

    /**
     * Clears all connection data.
     */
    void clear();
}
