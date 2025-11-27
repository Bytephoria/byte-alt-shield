package team.bytephoria.bytealtshield.infra.config.types.proxy;

import org.spongepowered.configurate.objectmapping.ConfigSerializable;
import org.spongepowered.configurate.objectmapping.meta.Setting;

@ConfigSerializable
public final class ProxyConfiguration {

    @Setting("settings")
    private ProxyConfigSettings settings = new ProxyConfigSettings();

    public ProxyConfigSettings settings() {
        return this.settings;
    }
}
