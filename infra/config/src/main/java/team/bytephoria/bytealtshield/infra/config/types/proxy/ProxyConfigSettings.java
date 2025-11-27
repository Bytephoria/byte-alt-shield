package team.bytephoria.bytealtshield.infra.config.types.proxy;

import org.spongepowered.configurate.objectmapping.ConfigSerializable;
import org.spongepowered.configurate.objectmapping.meta.Setting;
import team.bytephoria.bytealtshield.infra.config.types.backend.BackendConfigSettings;

@ConfigSerializable
public class ProxyConfigSettings extends BackendConfigSettings {

    @Setting("allowed-servers")
    private String[] allowedServers = {"survival-01"};

    public String[] allowedServers() {
        return this.allowedServers;
    }

}
