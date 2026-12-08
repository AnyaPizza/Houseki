package anya.pizza.houseki.mixin;

import anya.pizza.houseki.util.SpearEquipment;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MobEntity.class)
abstract class MobSpearDropMixin {
    @WrapOperation(
            method = "dropEquipment",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;setDamage(I)V")
    )
    private void houseki$wearDroppedSpear(ItemStack stack, int damage, Operation<Void> original) {
        original.call(stack, SpearEquipment.dropDamage(stack, (MobEntity) (Object) this, damage));
    }
}
