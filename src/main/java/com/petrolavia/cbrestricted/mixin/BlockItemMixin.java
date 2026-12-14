package com.petrolavia.cbrestricted.mixin;

import com.petrolavia.cbrestricted.PetrolaviaCBRestricted;
import net.minecraft.block.CommandBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.ActionResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockItem.class)
public abstract class BlockItemMixin {
    @Inject(method = "place(Lnet/minecraft/item/ItemPlacementContext;)Lnet/minecraft/util/ActionResult;",
            at = @At("HEAD"), cancellable = true)
    private void petrolaviacbrestricted$blockPlace(ItemPlacementContext context, CallbackInfoReturnable<ActionResult> cir) {
        BlockItem self = (BlockItem) (Object) this;
        if (self.getBlock() instanceof CommandBlock
                && context.getPlayer() instanceof ServerPlayerEntity player
                && !PetrolaviaCBRestricted.isAllowed(player)) {
            PetrolaviaCBRestricted.deny(player, "place");
            cir.setReturnValue(ActionResult.FAIL);
        }
    }
}
