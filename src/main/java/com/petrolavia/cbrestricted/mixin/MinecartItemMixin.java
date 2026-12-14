package com.petrolavia.cbrestricted.mixin;

import com.petrolavia.cbrestricted.PetrolaviaCBRestricted;
import net.minecraft.item.Items;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.MinecartItem;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.ActionResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecartItem.class)
public abstract class MinecartItemMixin {
    @Inject(method = "useOnBlock", at = @At("HEAD"), cancellable = true)
    private void petrolaviacbrestricted$blockMinecart(ItemUsageContext context, CallbackInfoReturnable<ActionResult> cir) {
        if (context.getStack().isOf(Items.COMMAND_BLOCK_MINECART)
                && context.getPlayer() instanceof ServerPlayerEntity player
                && !PetrolaviaCBRestricted.isAllowed(player)) {
            PetrolaviaCBRestricted.deny(player, "place");
            cir.setReturnValue(ActionResult.FAIL);
        }
    }
}
