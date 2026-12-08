package anya.pizza.houseki.mixin;

import anya.pizza.houseki.util.SpearEquipment;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(ZombieEntity.class)
abstract class ZombieSpearMixin {
    @ModifyArg(
            method = "initEquipment",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/mob/ZombieEntity;equipStack(Lnet/minecraft/entity/EquipmentSlot;Lnet/minecraft/item/ItemStack;)V"),
            index = 1
    )
    private ItemStack houseki$replaceSpawnSpear(ItemStack stack) {
        ZombieEntity zombie = (ZombieEntity) (Object) this;
        return SpearEquipment.isSpearCarrier(zombie)
                ? SpearEquipment.replaceVanillaSpear(stack, zombie.getRandom())
                : stack;
    }
}
