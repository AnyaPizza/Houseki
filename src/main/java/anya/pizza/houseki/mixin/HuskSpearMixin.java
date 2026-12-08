package anya.pizza.houseki.mixin;

import anya.pizza.houseki.util.SpearEquipment;
import net.minecraft.entity.mob.HuskEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(HuskEntity.class)
abstract class HuskSpearMixin {
    @ModifyArg(
            method = "initialize",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/mob/HuskEntity;equipStack(Lnet/minecraft/entity/EquipmentSlot;Lnet/minecraft/item/ItemStack;)V"),
            index = 1
    )
    private ItemStack houseki$replaceSpawnSpear(ItemStack stack) {
        return SpearEquipment.replaceVanillaSpear(stack, ((HuskEntity) (Object) this).getRandom());
    }
}
