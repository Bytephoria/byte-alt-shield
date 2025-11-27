
package team.bytephoria.bytealtshield.infra.config.types.backend;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;
import org.spongepowered.configurate.objectmapping.meta.Setting;

@ConfigSerializable
public final class BackendConfiguration {

    @Setting("settings")
    private BackendConfigSettings settings = new BackendConfigSettings();

    public BackendConfigSettings settings() {
        return this.settings;
    }

    @Contract(" -> new")
    public static @NotNull BackendConfiguration createDefault() {
        return new BackendConfiguration();
    }
}
