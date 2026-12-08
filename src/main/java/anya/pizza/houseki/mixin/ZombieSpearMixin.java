package anya.pizza.houseki.mixin;

import anya.pizza.houseki.util.SpearEquipment;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(Zombie.class)
abstract class ZombieSpearMixin {
    @ModifyArg(
            method = "populateDefaultEquipmentSlots",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/monster/zombie/Zombie;setItemSlot(Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V"),
            index = 1
    )
    private ItemStack houseki$replaceSpawnSpear(ItemStack stack) {
        Zombie zombie = (Zombie) (Object) this;
        return SpearEquipment.isSpearCarrier(zombie)
                ? SpearEquipment.replaceVanillaSpear(stack, zombie.getRandom())
                : stack;
    }
}
