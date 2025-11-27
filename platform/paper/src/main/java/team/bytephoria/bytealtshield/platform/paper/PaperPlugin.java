package team.bytephoria.bytealtshield.platform.paper;

import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.configurate.ConfigurationNode;
import team.bytephoria.bytealtshield.api.ConnectionService;
import team.bytephoria.bytealtshield.core.CoreConnectionService;
import team.bytephoria.bytealtshield.infra.adventure.ComponentSerializerAdapter;
import team.bytephoria.bytealtshield.infra.adventure.ComponentSerializerFactory;
import team.bytephoria.bytealtshield.infra.config.types.backend.BackendConfiguration;
import team.bytephoria.bytealtshield.infra.config.ConfigurationLoader;
import team.bytephoria.bytealtshield.platform.paper.listeners.PlayerJoinListener;
import team.bytephoria.bytealtshield.platform.paper.listeners.PlayerQuitListener;
import team.bytephoria.bytealtshield.platform.paper.service.PaperConnectionService;

import java.io.IOException;
import java.nio.file.Path;
import java.util.logging.Logger;

public final class PaperPlugin extends JavaPlugin {

    private BackendConfiguration backendConfiguration;
    private ConfigurationNode messageConfiguration;

    private ConnectionService connectionService;
    private PaperConnectionService paperConnectionService;

    private ComponentSerializerAdapter componentSerializerAdapter;

    @Override
    public void onEnable() {
        this.logger().info("Starting plugin...");

        if (!this.initializeConfiguration()) {
            this.logger().severe("Failed to initialize. Plugin will not function properly.");
            return;
        }

        this.componentSerializerAdapter = ComponentSerializerFactory.create(this.backendConfiguration.settings().serializer());
        this.connectionService = new CoreConnectionService();
        this.paperConnectionService = new PaperConnectionService(this.connectionService);

        this.registerAllowedServersCache();
        this.registerListeners();

        this.logger().info("Plugin has been started successfully!");
    }

    @Override
    public void onDisable() {
        this.componentSerializerAdapter = null;
        this.paperConnectionService = null;
        this.connectionService = null;
        this.messageConfiguration = null;
        this.backendConfiguration = null;
    }

    private void registerAllowedServersCache() {
        this.connectionService.registerServer(PaperConnectionService.DEFAULT_SERVER_NAME);
    }

    private boolean initializeConfiguration() {
        try {
            final Path dataDirectory = this.getDataFolder().toPath();
            this.backendConfiguration = ConfigurationLoader.loadMappedConfig(dataDirectory, "backend-config.yml", true, BackendConfiguration.class);
            this.messageConfiguration = ConfigurationLoader.loadNodeConfig(dataDirectory, "messages.yml", true);
            return true;
        } catch (IOException e) {
            this.logger().severe("Failed to load plugin configuration!");
            return false;
        }

    }

    private void registerListeners() {
        this.getServer().getPluginManager().registerEvents(new PlayerJoinListener(this), this);
        this.getServer().getPluginManager().registerEvents(new PlayerQuitListener(this), this);
    }

    public @NotNull Logger logger() {
        return this.getLogger();
    }

    public ComponentSerializerAdapter componentSerializerAdapter() {
        return this.componentSerializerAdapter;
    }

    public BackendConfiguration configuration() {
        return this.backendConfiguration;
    }

    public ConfigurationNode messageConfiguration() {
        return this.messageConfiguration;
    }

    public ConnectionService connectionService() {
        return this.connectionService;
    }

    public PaperConnectionService paperConnectionService() {
        return this.paperConnectionService;
    }
}
