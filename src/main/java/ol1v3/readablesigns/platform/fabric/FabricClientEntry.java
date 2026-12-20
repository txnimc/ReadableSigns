package ol1v3.readablesigns.platform.fabric;

//? fabric {
import ol1v3.readablesigns.ReadableSignsClient;
import net.fabricmc.api.ClientModInitializer;

public final class FabricClientEntry implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ReadableSignsClient.init();
    }
}
//?}
