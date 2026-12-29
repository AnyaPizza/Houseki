package anya.pizza.houseki.recipe;

import anya.pizza.houseki.Houseki;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;

public class ModSerializer {
    public static final RecipeSerializer<CrusherRecipe> CRUSHER_SERIALIZER = register("crusher", CrusherRecipe.SERIALIZER);
    public static final RecipeSerializer<FoundryMeltingRecipe> FOUNDRY_MELTING_SERIALIZER = register("melting", FoundryMeltingRecipe.SERIALIZER);
    public static final RecipeSerializer<FoundryCastingRecipe> FOUNDRY_CASTING_SERIALIZER = register("casting", FoundryCastingRecipe.SERIALIZER);
    public static final RecipeSerializer<HydroCrafterRecipe> HYDRO_CRAFTER_SERIALIZER = register("hcrafting", HydroCrafterRecipe.SERIALIZER);

    public static <T extends Recipe<?>> RecipeSerializer<T> register(String name, RecipeSerializer<T> serializer) {
        return Registry.register(BuiltInRegistries.RECIPE_SERIALIZER, Identifier.fromNamespaceAndPath(Houseki.MOD_ID, name), serializer);
    }

    public static void registerSerializers() {
        Houseki.LOGGER.info("Registering Serializers for " + Houseki.MOD_ID);
    }
}