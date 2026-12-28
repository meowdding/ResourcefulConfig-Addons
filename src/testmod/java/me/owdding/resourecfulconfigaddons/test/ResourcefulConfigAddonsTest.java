package me.owdding.resourecfulconfigaddons.test;

import com.teamresourceful.resourcefulconfig.api.client.ResourcefulConfigScreen;
import com.teamresourceful.resourcefulconfig.api.loader.Configurator;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.minecraft.client.Minecraft;

public class ResourcefulConfigAddonsTest implements ClientModInitializer {

    public static final Configurator configurator = new Configurator("resourcefulconfig-addons-testmod");

    @Override
    public void onInitializeClient() {
        configurator.register(TestConfig.class);

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, _) -> {
            dispatcher.register(ClientCommands.literal("rconfigaddonstest").executes(_ -> {
                Minecraft.getInstance().schedule(() -> Minecraft.getInstance().gui.setScreen(
                    ResourcefulConfigScreen.make(configurator, TestConfig.class).build()
                ));
                return 1;
            }));
        });
    }
}
