package anya.pizza.houseki.mixin;

import anya.pizza.houseki.util.SpearEquipment;
import net.minecraft.world.entity.monster.zombie.Husk;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(Husk.class)
abstract class HuskSpearMixin {
    @ModifyArg(
            method = "finalizeSpawn",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/monster/zombie/Husk;setItemSlot(Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V"),
            index = 1
    )
    private ItemStack houseki$replaceSpawnSpear(ItemStack stack) {
        return SpearEquipment.replaceVanillaSpear(stack, ((Husk) (Object) this).getRandom());
    }
}
