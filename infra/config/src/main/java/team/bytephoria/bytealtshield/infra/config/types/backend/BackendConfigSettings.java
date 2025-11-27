package team.bytephoria.bytealtshield.infra.config.types.backend;

import org.spongepowered.configurate.objectmapping.ConfigSerializable;
import org.spongepowered.configurate.objectmapping.meta.Setting;

@ConfigSerializable
public class BackendConfigSettings {

    @Setting("serializer")
    private String serializer = "MINI_MESSAGE";

    @Setting("global-limit")
    private int globalLimit = 1;

    public String serializer() {
        return this.serializer;
    }

    public int globalLimit() {
        return this.globalLimit;
    }

}
