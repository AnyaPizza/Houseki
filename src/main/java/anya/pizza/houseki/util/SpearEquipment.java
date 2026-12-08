package anya.pizza.houseki.util;

import anya.pizza.houseki.item.ModItems;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

public final class SpearEquipment {
    private SpearEquipment() {
    }

    public static boolean isSpearCarrier(MobEntity mob) {
        return mob.getType() == EntityType.ZOMBIE || mob.getType() == EntityType.HUSK;
    }

    public static ItemStack replaceVanillaSpear(ItemStack stack, Random random) {
        if (!stack.isOf(Items.IRON_SPEAR) || random.nextInt(10) != 0) {
            return stack;
        }
        return new ItemStack(random.nextBoolean() ? ModItems.ALUMINUM_SPEAR : ModItems.RAINBOW_PYRITE_SPEAR);
    }

    public static int dropDamage(ItemStack stack, MobEntity mob, int vanillaDamage) {
        if ((!stack.isOf(ModItems.ALUMINUM_SPEAR) && !stack.isOf(ModItems.RAINBOW_PYRITE_SPEAR))
                || !isSpearCarrier(mob)) {
            return vanillaDamage;
        }
        int maxDamage = stack.getMaxDamage();
        int remaining = MathHelper.nextInt(mob.getRandom(), MathHelper.ceil(maxDamage * 0.2F), MathHelper.floor(maxDamage * 0.4F));
        return maxDamage - remaining;
    }
}
