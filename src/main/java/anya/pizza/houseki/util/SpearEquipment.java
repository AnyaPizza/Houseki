package anya.pizza.houseki.util;

import anya.pizza.houseki.item.ModItems;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;

public final class SpearEquipment {
    private SpearEquipment() {
    }

    public static boolean isSpearCarrier(Mob mob) {
        return mob.getType() == EntityTypes.ZOMBIE || mob.getType() == EntityTypes.HUSK;
    }

    public static ItemStack replaceVanillaSpear(ItemStack stack, RandomSource random) {
        if (!stack.is(Items.IRON_SPEAR) || random.nextInt(10) != 0) {
            return stack;
        }
        return new ItemStack(random.nextBoolean() ? ModItems.ALUMINUM_SPEAR : ModItems.RAINBOW_PYRITE_SPEAR);
    }

    public static int dropDamage(ItemStack stack, Mob mob, int vanillaDamage) {
        if ((!stack.is(ModItems.ALUMINUM_SPEAR) && !stack.is(ModItems.RAINBOW_PYRITE_SPEAR))
                || !isSpearCarrier(mob)) {
            return vanillaDamage;
        }
        int maxDamage = stack.getMaxDamage();
        int remaining = Mth.nextInt(mob.getRandom(), Mth.ceil(maxDamage * 0.2F), Mth.floor(maxDamage * 0.4F));
        return maxDamage - remaining;
    }
}
