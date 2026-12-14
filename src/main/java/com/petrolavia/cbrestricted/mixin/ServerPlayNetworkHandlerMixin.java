package com.petrolavia.cbrestricted.mixin;

import com.petrolavia.cbrestricted.PetrolaviaCBRestricted;
import net.minecraft.network.packet.c2s.play.UpdateCommandBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateCommandBlockMinecartC2SPacket;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayNetworkHandler.class)
public abstract class ServerPlayNetworkHandlerMixin {
    @Shadow public ServerPlayerEntity player;

    @Inject(method = "onUpdateCommandBlock", at = @At("HEAD"), cancellable = true)
    private void petrolaviacbrestricted$blockEdit(UpdateCommandBlockC2SPacket packet, CallbackInfo ci) {
        if (!PetrolaviaCBRestricted.isAllowed(player)) {
            PetrolaviaCBRestricted.deny(player);
            ci.cancel();
        }
    }

    @Inject(method = "onUpdateCommandBlockMinecart", at = @At("HEAD"), cancellable = true)
    private void petrolaviacbrestricted$blockMinecartEdit(UpdateCommandBlockMinecartC2SPacket packet, CallbackInfo ci) {
        if (!PetrolaviaCBRestricted.isAllowed(player)) {
            PetrolaviaCBRestricted.deny(player);
            ci.cancel();
        }
    }
}
