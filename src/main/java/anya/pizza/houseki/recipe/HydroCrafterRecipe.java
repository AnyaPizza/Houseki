package anya.pizza.houseki.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;

public record HydroCrafterRecipe(Ingredient inputItem, Ingredient inputItem2, Item output, int hCraftingTime) implements Recipe<HydroCrafterRecipeInput> {
    public static final int DEFAULT_H_CRAFTING_TIME = 200;

    public static class Type implements RecipeType<HydroCrafterRecipe> {
        public static final Type INSTANCE = new Type();

        private Type() {}

        @Override
        public String toString() {
            return "hcrafting";
        }
    }

    public ItemStack getResult(HolderLookup.Provider registries) {
        return new ItemStack(this.output);
    }

    @Override
    public boolean matches(HydroCrafterRecipeInput input, Level level) {
        return this.inputItem.test(input.getItem(0));
    }

    @Override
    public ItemStack assemble(HydroCrafterRecipeInput input) {
        return new ItemStack(this.output);
    }

    @Override
    public boolean showNotification() {
        return true;
    }

    @Override
    public String group() {
        return "";
    }


    public static final RecipeSerializer<HydroCrafterRecipe> SERIALIZER = new RecipeSerializer<>(
            RecordCodecBuilder.mapCodec(inst -> inst.group(
                    Ingredient.CODEC.fieldOf("ingredient").forGetter(HydroCrafterRecipe::inputItem),
                    Ingredient.CODEC.fieldOf("ingredient").forGetter(HydroCrafterRecipe::inputItem2),
                    BuiltInRegistries.ITEM.byNameCodec().fieldOf("result").forGetter(HydroCrafterRecipe::output),
                    Codec.INT.optionalFieldOf("hCraftingTime", DEFAULT_H_CRAFTING_TIME).forGetter(HydroCrafterRecipe::hCraftingTime)
            ).apply(inst, HydroCrafterRecipe::new)),

            StreamCodec.composite(
                    Ingredient.CONTENTS_STREAM_CODEC, HydroCrafterRecipe::inputItem,
                    Ingredient.CONTENTS_STREAM_CODEC, HydroCrafterRecipe::inputItem2,
                    ByteBufCodecs.registry(Registries.ITEM), HydroCrafterRecipe::output,
                    ByteBufCodecs.VAR_INT.<RegistryFriendlyByteBuf>cast(), HydroCrafterRecipe::hCraftingTime,
                    HydroCrafterRecipe::new
            )
    );

    @Override
    public RecipeSerializer<? extends Recipe<HydroCrafterRecipeInput>> getSerializer() {
        return ModSerializer.HYDRO_CRAFTER_SERIALIZER;
    }

    @Override
    public RecipeType<? extends Recipe<HydroCrafterRecipeInput>> getType() {
        return ModTypes.HYDRO_CRAFTER_TYPE;
    }

    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.create(this.inputItem);
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return RecipeBookCategories.CRAFTING_MISC;
    }
}
