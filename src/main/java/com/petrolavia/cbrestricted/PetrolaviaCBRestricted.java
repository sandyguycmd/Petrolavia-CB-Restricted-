package com.petrolavia.cbrestricted;

import net.fabricmc.api.ModInitializer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class PetrolaviaCBRestricted implements ModInitializer {
    public static final int REQUIRED_LEVEL = 4;

    @Override
    public void onInitialize() {
        // Logic lives in the mixin.
    }

    public static boolean isAllowed(ServerPlayerEntity player) {
        return player.hasPermissionLevel(REQUIRED_LEVEL);
    }

    public static void deny(ServerPlayerEntity player) {
        deny(player, "edit");
    }

    public static void deny(ServerPlayerEntity player, String action) {
        // Packets arrive on the network thread; send feedback on the server thread.
        player.server.execute(() -> player.sendMessage(
                Text.literal("You need operator level " + REQUIRED_LEVEL + " to " + action + " command blocks.")
                        .formatted(Formatting.RED), true));
    }
}
