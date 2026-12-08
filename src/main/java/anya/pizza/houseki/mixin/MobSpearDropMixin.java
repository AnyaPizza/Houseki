package anya.pizza.houseki.mixin;

import anya.pizza.houseki.util.SpearEquipment;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Mob.class)
abstract class MobSpearDropMixin {
    @WrapOperation(
            method = "dropCustomDeathLoot",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;setDamageValue(I)V")
    )
    private void houseki$wearDroppedSpear(ItemStack stack, int damage, Operation<Void> original) {
        original.call(stack, SpearEquipment.dropDamage(stack, (Mob) (Object) this, damage));
    }
}
