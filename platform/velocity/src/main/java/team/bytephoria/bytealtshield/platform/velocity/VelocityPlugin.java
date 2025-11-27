
package team.bytephoria.bytealtshield.platform.velocity;

import com.google.inject.Inject;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.event.proxy.ProxyShutdownEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import com.velocitypowered.api.proxy.ProxyServer;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.spongepowered.configurate.ConfigurationNode;
import team.bytephoria.bytealtshield.api.ConnectionService;
import team.bytephoria.bytealtshield.core.CoreConnectionService;
import team.bytephoria.bytealtshield.infra.adventure.ComponentSerializerAdapter;
import team.bytephoria.bytealtshield.infra.adventure.ComponentSerializerFactory;
import team.bytephoria.bytealtshield.infra.config.ConfigurationLoader;
import team.bytephoria.bytealtshield.infra.config.types.proxy.ProxyConfiguration;
import team.bytephoria.bytealtshield.platform.velocity.listeners.DisconnectListener;
import team.bytephoria.bytealtshield.platform.velocity.listeners.ServerPreConnectListener;
import team.bytephoria.bytealtshield.platform.velocity.service.VelocityConnectionService;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;

@Plugin(
        name = "ByteAltShield",
        id = "byte-alt-shield",
        version = "1.0.0",
        description = "Prevents players from joining with multiple accounts at the same time.",
        authors = { "Bytephoria" }
)
public final class VelocityPlugin {

    private final ProxyServer proxyServer;
    private final Logger logger;
    private final Path dataDirectory;

    private ProxyConfiguration proxyConfiguration;
    private ConfigurationNode messageConfiguration;

    private ConnectionService connectionService;
    private VelocityConnectionService velocityConnectionService;

    private ComponentSerializerAdapter componentSerializerAdapter;

    @Inject
    public VelocityPlugin(
            final @NotNull ProxyServer proxyServer,
            final @NotNull Logger logger,
            final @NotNull @DataDirectory Path dataDirectory
    ) {
        this.proxyServer = proxyServer;
        this.logger = logger;
        this.dataDirectory = dataDirectory;
    }

    @Subscribe
    public void onProxyInitialization(final @NotNull ProxyInitializeEvent event) {
        this.logger.info("Starting plugin...");

        if (!this.initializeConfiguration()) {
            this.logger.error("Failed to initialize. Plugin will not function properly.");
            return;
        }

        this.componentSerializerAdapter = ComponentSerializerFactory.create(this.proxyConfiguration.settings().serializer());
        this.connectionService = new CoreConnectionService();
        this.velocityConnectionService = new VelocityConnectionService(this.connectionService);

        this.registerAllowedServersCache();

        this.registerListeners();

        this.logger.info("Plugin has been started successfully!");
    }

    @Subscribe
    public void onProxyShutdown(final @NotNull ProxyShutdownEvent shutdownEvent) {
        this.componentSerializerAdapter = null;
        this.velocityConnectionService = null;
        this.connectionService = null;
        this.messageConfiguration = null;
        this.proxyConfiguration = null;
    }

    private void registerAllowedServersCache() {
        Arrays.stream(this.proxyConfiguration.settings().allowedServers())
                .forEach(server -> this.connectionService.registerServer(server));
    }

    private boolean initializeConfiguration() {
        try {
            this.proxyConfiguration = ConfigurationLoader.loadMappedConfig(this.dataDirectory, "proxy-config.yml", true, ProxyConfiguration.class);
            this.messageConfiguration = ConfigurationLoader.loadNodeConfig(this.dataDirectory, "messages.yml", true);
            return true;
        } catch (IOException e) {
            this.logger.error("Failed to load plugin configuration!", e);
            return false;
        }
    }

    private void registerListeners() {
        this.proxyServer.getEventManager().register(this, new ServerPreConnectListener(this));
        this.proxyServer.getEventManager().register(this, new DisconnectListener(this));
    }

    public ConfigurationNode messageConfiguration() {
        return this.messageConfiguration;
    }

    public ComponentSerializerAdapter componentSerializerAdapter() {
        return this.componentSerializerAdapter;
    }

    public VelocityConnectionService velocityConnectionService() {
        return this.velocityConnectionService;
    }

    public ProxyServer proxyServer() {
        return this.proxyServer;
    }

    public Logger logger() {
        return this.logger;
    }

    public ProxyConfiguration configuration() {
        return this.proxyConfiguration;
    }

}
