package loggamja.sync.server;

import loggamja.sync.TickSyncConfig;
import loggamja.sync.TickSyncProtocol;
import net.fabricmc.api.ModInitializer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
//? if >=1.21.2 {
import net.fabricmc.api.EnvType;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
//?}

public class TickSyncServer implements ModInitializer {
    public static volatile MinecraftServer server;

    @Override
    public void onInitialize() {
        TickSyncProtocol.register();

        // 틱 End 패킷은 1.21.2부터 있음

        //? if >=1.21.2 {
        if (FabricLoader.getInstance().getEnvironmentType() != EnvType.SERVER) return;

        TickSyncConfig.INSTANCE.load();
        ServerLifecycleEvents.SERVER_STARTING.register(startingServer -> server = startingServer);

        // 클라이언트 사이드가 있는 경우 통신
        ServerPlayNetworking.registerGlobalReceiver(TickSyncProtocol.Hello.TYPE, (payload, context) ->
            ((TickSyncSessionHolder) context.player().connection).ticksync$getSession().onClientModHello());

        ServerTickEvents.END_SERVER_TICK.register(this::sendPingToClient);
        //?}
    }
    void sendPingToClient(MinecraftServer server) {
        if (server.tickRateManager().isSprinting()) return;

        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            ((TickSyncSessionHolder) player.connection).ticksync$getSession().sendPing();
        }
    }
}
