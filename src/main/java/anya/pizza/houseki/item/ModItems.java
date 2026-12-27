package anya.pizza.houseki.item;

import anya.pizza.houseki.Houseki;
import anya.pizza.houseki.block.ModBlocks;
import anya.pizza.houseki.item.custom.*;
import anya.pizza.houseki.trim.ModTrimMaterials;
import net.minecraft.core.dispenser.DispenseBehaviorIds;
import net.minecraft.world.item.*;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.function.Function;

public class ModItems {
    //Items
    public static final Item RAINBOW_PYRITE = registerItem("rainbow_pyrite", setting -> new Item(setting.trimMaterial(ModTrimMaterials.RAINBOW_PYRITE)));
    public static final Item PINKU = registerItem("pinku", setting -> new Item(setting.trimMaterial(ModTrimMaterials.PINKU)));
    public static final Item PINKU_SHARD = registerItem("pinku_shard", Item::new);
    public static final Item WOLFRAMITE = registerItem("wolframite", Item::new);
    public static final Item SCHEELITE = registerItem("scheelite", Item::new);
    public static final Item TUNGSTEN = registerItem("tungsten", setting -> new Item(setting.fireResistant()));
    public static final Item CRUSHED_BAUXITE = registerItem("crushed_bauxite", Item::new);
    public static final Item ALUMINUM = registerItem("aluminum", Item::new);
    public static final Item SAPPHIRE = registerItem("sapphire", setting -> new Item(setting.trimMaterial(ModTrimMaterials.SAPPHIRE)));
    public static final Item NEPHRITE = registerItem("nephrite", setting -> new Item(setting.trimMaterial(ModTrimMaterials.NEPHRITE)));
    public static final Item JADEITE = registerItem("jadeite", setting -> new Item(setting.trimMaterial(ModTrimMaterials.JADEITE)));
    public static final Item PLATINUM = registerItem("platinum", Item::new);
    public static final Item PLATINUM_NUGGET = registerItem("platinum_nugget", Item::new);
    public static final Item SULFUR_POWDER = registerItem("sulfur_powder", properties ->  new Item(properties.cookingFuel(ContextIntProviders.COOKING_TIME_COAL)));
    public static final Item CRUDE_IRON = registerItem("crude_iron", Item::new);
    public static final Item STEEL = registerItem("steel", Item::new);
    public static final Item CAST_STEEL = registerItem("cast_steel", setting -> new Item(setting.trimMaterial(ModTrimMaterials.CAST_STEEL)));
    public static final Item NICKEL_POWDER = registerItem("nickel_powder", Item::new);
    public static final Item TUNGSTEN_POWDER = registerItem("tungsten_powder", Item::new);
    public static final Item METEORIC_IRON_INGOT = registerItem("meteoric_iron_ingot", Item::new);
    public static final Item SUGILITE = registerItem("sugilite", setting -> new Item(setting.trimMaterial(ModTrimMaterials.SUGILITE)));
    public static final Item BISMUTH = registerItem("bismuth", setting -> new Item(setting.trimMaterial(ModTrimMaterials.BISMUTH)));
    public static final Item GYPSUM_DUST = registerItem("gypsum_dust", setting -> new BoneMealItem(setting.dispensed(DispenseBehaviorIds.BONE_MEAL)));
    public static final Item PLASTER = registerItem("plaster", Item::new);

    public static final Item TUNGSTEN_DRILL_BIT = registerItem("tungsten_drill_bit", setting -> new Item(setting.fireResistant()));
    public static final Item SIMPLE_DRILL_HEAD = registerItem("simple_drill_head", Item::new);
    public static final Item ENHANCED_DRILL_HEAD = registerItem("enhanced_drill_head", Item::new);
    public static final Item ADVANCED_DRILL_HEAD = registerItem("advanced_drill_head", Item::new);
    public static final Item PREMIUM_DRILL_HEAD = registerItem("premium_drill_head", Item::new);
    public static final Item DIAMOND_DRILL_BIT = registerItem("diamond_drill_bit", Item::new);

    public static final Item BLOCK_OF_TUNGSTEN = registerItem("block_of_tungsten", setting -> new BlockItem(ModBlocks.BLOCK_OF_TUNGSTEN_B, setting.fireResistant()));

    public static final Item PINKU_UPGRADE_SMITHING_TEMPLATE = registerItem("pinku_upgrade_smithing_template", PinkuTemplateItem::createPinkuUpgrade);
    public static final Item DRILL_UPGRADE_SMITHING_TEMPLATE = registerItem("drill_upgrade_smithing_template", DrillTemplateItem::createDrillUpgrade);

    //Tools
    public static final Item PINKU_PICKAXE = registerItem("pinku_pickaxe", setting -> new Item(setting.pickaxe(ModToolMaterials.PINKU, 8, 1.5f)));
    public static final Item PINKU_AXE = registerItem("pinku_axe", setting -> new Item(setting.axe(ModToolMaterials.PINKU, 12, 1.3f)));
    public static final Item PINKU_SHOVEL = registerItem("pinku_shovel", setting -> new Item(setting.shovel(ModToolMaterials.PINKU, 6, 1.3f)));
    public static final Item PINKU_SWORD = registerItem("pinku_sword", setting -> new Item(setting.sword(ModToolMaterials.PINKU, 10, 1.9f)));
    public static final Item PINKU_HOE = registerItem("pinku_hoe", setting -> new Item(setting.hoe(ModToolMaterials.PINKU, 2, 4.5f)));
    public static final Item PINKU_SPEAR = registerItem("pinku_spear", setting -> new Item(setting.spear(ModToolMaterials.PINKU, 1.5F, 1.4F, 0.2F,
            2.0F, 6.0F, 4.5F, 5.0F, 8.10F, 4.4F)));

    public static final Item RAINBOW_PYRITE_PICKAXE = registerItem("rainbow_pyrite_pickaxe", setting -> new Item(setting.pickaxe(ModToolMaterials.RAINBOW_PYRITE, 0, 1.3f)));
    public static final Item RAINBOW_PYRITE_AXE = registerItem("rainbow_pyrite_axe", setting -> new Item(setting.axe(ModToolMaterials.RAINBOW_PYRITE, 4, 1.0f)));
    public static final Item RAINBOW_PYRITE_SHOVEL = registerItem("rainbow_pyrite_shovel", setting -> new Item(setting.shovel(ModToolMaterials.RAINBOW_PYRITE, 1, 1.0f)));
    public static final Item RAINBOW_PYRITE_SWORD = registerItem("rainbow_pyrite_sword", setting -> new Item(setting.sword(ModToolMaterials.RAINBOW_PYRITE, 2, 1.3f)));
    public static final Item RAINBOW_PYRITE_HOE = registerItem("rainbow_pyrite_hoe", setting -> new Item(setting.hoe(ModToolMaterials.RAINBOW_PYRITE, -4, 4.0f)));
    public static final Item RAINBOW_PYRITE_SPEAR = registerItem("rainbow_pyrite_spear", setting -> new Item(setting.spear(ModToolMaterials.RAINBOW_PYRITE, 0.90F, 0.99F, 0.6F,
            2.5F, 8.0F, 6.75F, 5.1F, 11.25F, 4.6F)));

    public static final Item TUNGSTEN_PICKAXE = registerItem("tungsten_pickaxe", setting -> new Item(setting.pickaxe(ModToolMaterials.TUNGSTEN, 1, 1.4f).fireResistant()));
    public static final Item TUNGSTEN_AXE = registerItem("tungsten_axe", setting -> new Item(setting.axe(ModToolMaterials.TUNGSTEN, 4.5f, 1.1f).fireResistant()));
    public static final Item TUNGSTEN_SHOVEL = registerItem("tungsten_shovel", setting -> new Item(setting.shovel(ModToolMaterials.TUNGSTEN, 0.5f, 1.1f).fireResistant()));
    public static final Item TUNGSTEN_SWORD = registerItem("tungsten_sword", setting -> new TungstenSwordItem(ModToolMaterials.TUNGSTEN, 2, 1.7f, setting.fireResistant()));
    public static final Item TUNGSTEN_HOE = registerItem("tungsten_hoe", setting -> new Item(setting.hoe(ModToolMaterials.TUNGSTEN, -4, 4.1f).fireResistant()));
    public static final Item TUNGSTEN_SPEAR = registerItem("tungsten_spear", setting -> new Item(setting.spear(ModToolMaterials.TUNGSTEN, 1.13F, 1.2F, 0.3F,
            2.5F, 7.0F, 5.5F, 5.1F, 8.75F, 4.6F).fireResistant()));

    public static final Item SIMPLE_TUNGSTEN_DRILL = registerItem("simple_tungsten_drill", setting -> new Item(setting.pickaxe(ModToolMaterials.TUNGSTEN_DRILL, 2, 1.9f).fireResistant()));
    public static final Item ENHANCED_TUNGSTEN_DRILL = registerItem("enhanced_tungsten_drill", setting -> new EnhancedDrillItem(ModToolMaterials.ENHANCED_TUNGSTEN_DRILL, 2.5f, 2.3f, setting.fireResistant()));
    public static final Item ADVANCED_TUNGSTEN_DRILL = registerItem("advanced_tungsten_drill", setting -> new AdvancedDrillItem(ModToolMaterials.ADVANCED_TUNGSTEN_DRILL, 3, 2.9f, setting.fireResistant()));
    public static final Item PREMIUM_TUNGSTEN_DRILL = registerItem("premium_tungsten_drill", setting -> new PremiumDrillItem(ModToolMaterials.PREMIUM_TUNGSTEN_DRILL, 3.5f, 3.5f, setting.fireResistant()));

    public static final Item ALUMINUM_PICKAXE = registerItem("aluminum_pickaxe", setting -> new Item(setting.pickaxe(ModToolMaterials.ALUMINUM, 0, 1.3f)));
    public static final Item ALUMINUM_AXE = registerItem("aluminum_axe", setting -> new Item(setting.axe(ModToolMaterials.ALUMINUM, 4, 1)));
    public static final Item ALUMINUM_SHOVEL = registerItem("aluminum_shovel", setting -> new Item(setting.shovel(ModToolMaterials.ALUMINUM, 0, 1)));
    public static final Item ALUMINUM_SWORD = registerItem("aluminum_sword", setting -> new Item(setting.sword(ModToolMaterials.ALUMINUM, 2, 1.3f)));
    public static final Item ALUMINUM_HOE = registerItem("aluminum_hoe", setting -> new Item(setting.hoe(ModToolMaterials.ALUMINUM, -3, 4)));
    public static final Item ALUMINUM_SPEAR = registerItem("aluminum_spear", setting -> new Item(setting.spear(ModToolMaterials.ALUMINUM, 0.94F, 0.96F, 0.5F,
            2.5F, 8.0F, 6.75F, 5.1F, 11.25F, 4.6F)));

    public static final Item SAPPHIRE_PICKAXE = registerItem("sapphire_pickaxe", setting -> new Item(setting.pickaxe(ModToolMaterials.SAPPHIRE, 1, 2.4f)));
    public static final Item SAPPHIRE_AXE = registerItem("sapphire_axe", setting -> new Item(setting.axe(ModToolMaterials.SAPPHIRE, 5, 2.1f)));
    public static final Item SAPPHIRE_SHOVEL = registerItem("sapphire_shovel", setting -> new Item(setting.shovel(ModToolMaterials.SAPPHIRE, 2, 2.1f)));
    public static final Item SAPPHIRE_SWORD = registerItem("sapphire_sword", setting -> new Item(setting.sword(ModToolMaterials.SAPPHIRE, 3, 2.7f)));
    public static final Item SAPPHIRE_HOE = registerItem("sapphire_hoe", setting -> new Item(setting.hoe(ModToolMaterials.SAPPHIRE, -4, 5.1f)));
    public static final Item SAPPHIRE_SPEAR = registerItem("sapphire_spear", setting -> new Item(setting.spear(ModToolMaterials.SAPPHIRE,1.00F, 1.075F, 0.4F,
            3.0F, 7.5F, 6.5F, 5.1F, 9.0F, 4.6F)));

    public static final Item NEPHRITE_PICKAXE = registerItem("nephrite_pickaxe", setting -> new Item(setting.pickaxe(ModToolMaterials.NEPHRITE, 0, 1.3f)));
    public static final Item NEPHRITE_AXE = registerItem("nephrite_axe", setting -> new Item(setting.axe(ModToolMaterials.NEPHRITE, 4, 1)));
    public static final Item NEPHRITE_SHOVEL = registerItem("nephrite_shovel", setting -> new Item(setting.shovel(ModToolMaterials.NEPHRITE, 1, 1)));
    public static final Item NEPHRITE_SWORD = registerItem("nephrite_sword", setting -> new Item(setting.sword(ModToolMaterials.NEPHRITE, 2, 1.5f)));
    public static final Item NEPHRITE_HOE = registerItem("nephrite_hoe", setting -> new Item(setting.hoe(ModToolMaterials.NEPHRITE, -4, 4)));
    public static final Item NEPHRITE_SPEAR = registerItem("nephrite_spear", setting -> new Item(setting.spear(ModToolMaterials.NEPHRITE, 1.04F, 1.075F, 0.5F,
            3.0F, 7.0F, 6.5F, 5.1F, 10.0F, 4.6F)));

    public static final Item JADEITE_PICKAXE = registerItem("jadeite_pickaxe", setting -> new Item(setting.pickaxe(ModToolMaterials.JADEITE, 0.5f, 1.3f)));
    public static final Item JADEITE_AXE = registerItem("jadeite_axe", setting -> new Item(setting.axe(ModToolMaterials.JADEITE, 4.5f, 1)));
    public static final Item JADEITE_SHOVEL = registerItem("jadeite_shovel", setting -> new Item(setting.shovel(ModToolMaterials.JADEITE, 1.5f, 1)));
    public static final Item JADEITE_SWORD = registerItem("jadeite_sword", setting -> new Item(setting.sword(ModToolMaterials.JADEITE, 2, 1.5f)));
    public static final Item JADEITE_HOE = registerItem("jadeite_hoe", setting -> new Item(setting.hoe(ModToolMaterials.JADEITE, -3.5f, 4)));
    public static final Item JADEITE_SPEAR = registerItem("jadeite_spear", setting -> new Item(setting.spear(ModToolMaterials.JADEITE, 1.15F, 1.2F, 0.4F,
            2.5F, 7.0F, 5.5F, 5.1F, 8.65F, 4.5F)));

    public static final Item PLATINUM_PICKAXE = registerItem("platinum_pickaxe", setting -> new Item(setting.pickaxe(ModToolMaterials.PLATINUM, 1, 1.4f)));
    public static final Item PLATINUM_AXE = registerItem("platinum_axe", setting -> new Item(setting.axe(ModToolMaterials.PLATINUM, 4.5f, 1.1f)));
    public static final Item PLATINUM_SHOVEL = registerItem("platinum_shovel", setting -> new Item(setting.shovel(ModToolMaterials.PLATINUM, 0.5f, 1.1f)));
    public static final Item PLATINUM_SWORD = registerItem("platinum_sword", setting -> new Item(setting.sword(ModToolMaterials.PLATINUM, 2, 1.7f)));
    public static final Item PLATINUM_HOE = registerItem("platinum_hoe", setting -> new Item(setting.hoe(ModToolMaterials.PLATINUM, -4, 4.1f)));
    public static final Item PLATINUM_SPEAR = registerItem("platinum_spear", setting -> new Item(setting.spear(ModToolMaterials.PLATINUM, 1.13F, 1.5F, 0.3F,
            2.5F, 7.0F, 5.5F, 5.1F, 7.75F, 4.6F)));

    public static final Item CAST_STEEL_PICKAXE = registerItem("cast_steel_pickaxe", setting -> new Item(setting.pickaxe(ModToolMaterials.CAST_STEEL, 1, 1.0f)));
    public static final Item CAST_STEEL_AXE = registerItem("cast_steel_axe", setting -> new Item(setting.axe(ModToolMaterials.CAST_STEEL, 4.5f, 1.0f)));
    public static final Item CAST_STEEL_SHOVEL = registerItem("cast_steel_shovel", setting -> new Item(setting.shovel(ModToolMaterials.CAST_STEEL, 0.3f, 1.0f)));
    public static final Item CAST_STEEL_SWORD = registerItem("cast_steel_sword", setting -> new Item(setting.sword(ModToolMaterials.CAST_STEEL, 3, 1.0f)));
    public static final Item CAST_STEEL_HOE = registerItem("cast_steel_hoe", setting -> new Item(setting.hoe(ModToolMaterials.CAST_STEEL, -4.5f, 4.0f)));
    public static final Item CAST_STEEL_SPEAR = registerItem("cast_steel_spear", setting -> new Item(setting.spear(ModToolMaterials.CAST_STEEL, 1.10F, 1.13F, 0.4F,
            2.7F, 7.3F, 5.7F, 5.1F, 9.35F, 4.6F)));

    public static final Item METEORIC_IRON_PICKAXE = registerItem("meteoric_iron_pickaxe", setting -> new Item(setting.pickaxe(ModToolMaterials.METEORIC_IRON, 1, 1.5f)));
    public static final Item METEORIC_IRON_AXE = registerItem("meteoric_iron_axe", setting -> new Item(setting.axe(ModToolMaterials.METEORIC_IRON, 5.5f, 1.5f)));
    public static final Item METEORIC_IRON_SHOVEL = registerItem("meteoric_iron_shovel", setting -> new Item(setting.shovel(ModToolMaterials.METEORIC_IRON, 0.5f, 1.0f)));
    public static final Item METEORIC_IRON_SWORD = registerItem("meteoric_iron_sword", setting -> new Item(setting.sword(ModToolMaterials.METEORIC_IRON, 4, 1.0f)));
    public static final Item METEORIC_IRON_HOE = registerItem("meteoric_iron_hoe", setting -> new Item(setting.hoe(ModToolMaterials.METEORIC_IRON, -3.5f, 4.0f)));
    public static final Item METEORIC_IRON_SPEAR = registerItem("meteoric_iron_spear", setting -> new Item(setting.spear(ModToolMaterials.METEORIC_IRON, 1.00F, 1.15F, 0.3F,
            2.7F, 7.3F, 5.7F, 4.1F, 7.35F, 4.6F)));

    public static final Item SIMPLE_DIAMOND_DRILL = registerItem("simple_diamond_drill", setting -> new Item(setting.pickaxe(ModToolMaterials.DIAMOND_DRILL, 1, -2.8f).fireResistant()));
    public static final Item ENHANCED_DIAMOND_DRILL = registerItem("enhanced_diamond_drill", setting -> new EnhancedDrillItem(ModToolMaterials.ENHANCED_DIAMOND_DRILL, 1, -2.1f, setting.fireResistant()));
    public static final Item ADVANCED_DIAMOND_DRILL = registerItem("advanced_diamond_drill", setting -> new AdvancedDrillItem(ModToolMaterials.ADVANCED_DIAMOND_DRILL, 1.3f, -2.0f, setting.fireResistant()));
    public static final Item PREMIUM_DIAMOND_DRILL = registerItem("premium_diamond_drill", setting -> new PremiumDrillItem(ModToolMaterials.PREMIUM_DIAMOND_DRILL, 1.5f, -1.8f, setting.fireResistant()));

    //Armor
    public static final Item PINKU_HELMET = registerItem("pinku_helmet", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.PINKU_MATERIAL, ArmorType.HELMET)));
    public static final Item PINKU_CHESTPLATE = registerItem("pinku_chestplate", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.PINKU_MATERIAL, ArmorType.CHESTPLATE)));
    public static final Item PINKU_LEGGINGS = registerItem("pinku_leggings", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.PINKU_MATERIAL, ArmorType.LEGGINGS)));
    public static final Item PINKU_BOOTS = registerItem("pinku_boots", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.PINKU_MATERIAL, ArmorType.BOOTS)));

    public static final Item RAINBOW_PYRITE_HELMET = registerItem("rainbow_pyrite_helmet", setting -> new ModArmorItem(setting.humanoidArmor(ModArmorMaterials.RAINBOW_MATERIAL, ArmorType.HELMET)));
    public static final Item RAINBOW_PYRITE_CHESTPLATE = registerItem("rainbow_pyrite_chestplate", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.RAINBOW_MATERIAL, ArmorType.CHESTPLATE)));
    public static final Item RAINBOW_PYRITE_LEGGINGS = registerItem("rainbow_pyrite_leggings", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.RAINBOW_MATERIAL, ArmorType.LEGGINGS)));
    public static final Item RAINBOW_PYRITE_BOOTS = registerItem("rainbow_pyrite_boots", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.RAINBOW_MATERIAL, ArmorType.BOOTS)));

    public static final Item TUNGSTEN_HELMET = registerItem("tungsten_helmet", setting -> new ModArmorItem(setting.humanoidArmor(ModArmorMaterials.TUNGSTEN_MATERIAL, ArmorType.HELMET).fireResistant()));
    public static final Item TUNGSTEN_CHESTPLATE = registerItem("tungsten_chestplate", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.TUNGSTEN_MATERIAL, ArmorType.CHESTPLATE).fireResistant()));
    public static final Item TUNGSTEN_LEGGINGS = registerItem("tungsten_leggings", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.TUNGSTEN_MATERIAL, ArmorType.LEGGINGS).fireResistant()));
    public static final Item TUNGSTEN_BOOTS = registerItem("tungsten_boots", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.TUNGSTEN_MATERIAL, ArmorType.BOOTS).fireResistant()));

    public static final Item ALUMINUM_HELMET = registerItem("aluminum_helmet", setting -> new ModArmorItem(setting.humanoidArmor(ModArmorMaterials.ALUMINUM_MATERIAL, ArmorType.HELMET)));
    public static final Item ALUMINUM_CHESTPLATE = registerItem("aluminum_chestplate", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.ALUMINUM_MATERIAL, ArmorType.CHESTPLATE)));
    public static final Item ALUMINUM_LEGGINGS = registerItem("aluminum_leggings", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.ALUMINUM_MATERIAL, ArmorType.LEGGINGS)));
    public static final Item ALUMINUM_BOOTS = registerItem("aluminum_boots", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.ALUMINUM_MATERIAL, ArmorType.BOOTS)));

    public static final Item SAPPHIRE_HELMET = registerItem("sapphire_helmet", setting -> new ModArmorItem(setting.humanoidArmor(ModArmorMaterials.SAPPHIRE_MATERIAL, ArmorType.HELMET)));
    public static final Item SAPPHIRE_CHESTPLATE = registerItem("sapphire_chestplate", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.SAPPHIRE_MATERIAL, ArmorType.CHESTPLATE)));
    public static final Item SAPPHIRE_LEGGINGS = registerItem("sapphire_leggings", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.SAPPHIRE_MATERIAL, ArmorType.LEGGINGS)));
    public static final Item SAPPHIRE_BOOTS = registerItem("sapphire_boots", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.SAPPHIRE_MATERIAL, ArmorType.BOOTS)));

    public static final Item NEPHRITE_HELMET = registerItem("nephrite_helmet", setting -> new ModArmorItem(setting.humanoidArmor(ModArmorMaterials.NEPHRITE_MATERIAL, ArmorType.HELMET)));
    public static final Item NEPHRITE_CHESTPLATE = registerItem("nephrite_chestplate", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.NEPHRITE_MATERIAL, ArmorType.CHESTPLATE)));
    public static final Item NEPHRITE_LEGGINGS = registerItem("nephrite_leggings", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.NEPHRITE_MATERIAL, ArmorType.LEGGINGS)));
    public static final Item NEPHRITE_BOOTS = registerItem("nephrite_boots", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.NEPHRITE_MATERIAL, ArmorType.BOOTS)));

    public static final Item JADEITE_HELMET = registerItem("jadeite_helmet", setting -> new ModArmorItem(setting.humanoidArmor(ModArmorMaterials.JADEITE_MATERIAL, ArmorType.HELMET)));
    public static final Item JADEITE_CHESTPLATE = registerItem("jadeite_chestplate", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.JADEITE_MATERIAL, ArmorType.CHESTPLATE)));
    public static final Item JADEITE_LEGGINGS = registerItem("jadeite_leggings", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.JADEITE_MATERIAL, ArmorType.LEGGINGS)));
    public static final Item JADEITE_BOOTS = registerItem("jadeite_boots", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.JADEITE_MATERIAL, ArmorType.BOOTS)));

    public static final Item PLATINUM_HELMET = registerItem("platinum_helmet", setting -> new ModArmorItem(setting.humanoidArmor(ModArmorMaterials.PLATINUM_MATERIAL, ArmorType.HELMET)));
    public static final Item PLATINUM_CHESTPLATE = registerItem("platinum_chestplate", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.PLATINUM_MATERIAL, ArmorType.CHESTPLATE)));
    public static final Item PLATINUM_LEGGINGS = registerItem("platinum_leggings", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.PLATINUM_MATERIAL, ArmorType.LEGGINGS)));
    public static final Item PLATINUM_BOOTS = registerItem("platinum_boots", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.PLATINUM_MATERIAL, ArmorType.BOOTS)));

    public static final Item CAST_STEEL_HELMET = registerItem("cast_steel_helmet", setting -> new ModArmorItem(setting.humanoidArmor(ModArmorMaterials.CAST_STEEL_MATERIAL, ArmorType.HELMET)));
    public static final Item CAST_STEEL_CHESTPLATE = registerItem("cast_steel_chestplate", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.CAST_STEEL_MATERIAL, ArmorType.CHESTPLATE)));
    public static final Item CAST_STEEL_LEGGINGS = registerItem("cast_steel_leggings", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.CAST_STEEL_MATERIAL, ArmorType.LEGGINGS)));
    public static final Item CAST_STEEL_BOOTS = registerItem("cast_steel_boots", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.CAST_STEEL_MATERIAL, ArmorType.BOOTS)));

    public static final Item METEORIC_IRON_HELMET = registerItem("meteoric_iron_helmet", setting -> new ModArmorItem(setting.humanoidArmor(ModArmorMaterials.METEORIC_IRON_MATERIAL, ArmorType.HELMET)));
    public static final Item METEORIC_IRON_CHESTPLATE = registerItem("meteoric_iron_chestplate", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.METEORIC_IRON_MATERIAL, ArmorType.CHESTPLATE)));
    public static final Item METEORIC_IRON_BOOTS = registerItem("meteoric_iron_boots", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.METEORIC_IRON_MATERIAL, ArmorType.BOOTS)));
    public static final Item METEORIC_IRON_LEGGINGS = registerItem("meteoric_iron_leggings", setting -> new Item(setting.humanoidArmor(ModArmorMaterials.METEORIC_IRON_MATERIAL, ArmorType.LEGGINGS)));

    //Horse Armor
    public static final Item PINKU_HORSE_ARMOR = registerItem("pinku_horse_armor", setting -> new Item(setting.horseArmor(ModArmorMaterials.PINKU_MATERIAL).stacksTo(1)));
    public static final Item RAINBOW_PYRITE_HORSE_ARMOR = registerItem("rainbow_pyrite_horse_armor", setting -> new Item(setting.horseArmor(ModArmorMaterials.RAINBOW_MATERIAL).stacksTo(1)));
    public static final Item TUNGSTEN_HORSE_ARMOR = registerItem("tungsten_horse_armor", setting -> new Item(setting.horseArmor(ModArmorMaterials.TUNGSTEN_MATERIAL).stacksTo(1).fireResistant()));
    public static final Item ALUMINUM_HORSE_ARMOR = registerItem("aluminum_horse_armor", setting -> new Item(setting.horseArmor(ModArmorMaterials.ALUMINUM_MATERIAL).stacksTo(1)));
    public static final Item SAPPHIRE_HORSE_ARMOR = registerItem("sapphire_horse_armor", setting -> new Item(setting.horseArmor(ModArmorMaterials.SAPPHIRE_MATERIAL).stacksTo(1)));
    public static final Item PLATINUM_HORSE_ARMOR = registerItem("platinum_horse_armor", setting -> new Item(setting.horseArmor(ModArmorMaterials.PLATINUM_MATERIAL).stacksTo(1)));
    public static final Item CAST_STEEL_HORSE_ARMOR = registerItem("cast_steel_horse_armor", setting -> new Item(setting.horseArmor(ModArmorMaterials.CAST_STEEL_MATERIAL).stacksTo(1)));
    public static final Item NEPHRITE_HORSE_ARMOR = registerItem("nephrite_horse_armor", setting -> new Item(setting.horseArmor(ModArmorMaterials.NEPHRITE_MATERIAL).stacksTo(1)));
    public static final Item JADEITE_HORSE_ARMOR = registerItem("jadeite_horse_armor", setting -> new Item(setting.horseArmor(ModArmorMaterials.JADEITE_MATERIAL).stacksTo(1)));
    public static final Item METEORIC_IRON_HORSE_ARMOR = registerItem("meteoric_iron_horse_armor", setting -> new Item(setting.horseArmor(ModArmorMaterials.METEORIC_IRON_MATERIAL).stacksTo(1)));

    //Nautilus Armor
    public static final Item PINKU_NAUTILUS_ARMOR = registerItem("pinku_nautilus_armor", setting -> new Item(setting.nautilusArmor(ModArmorMaterials.PINKU_MATERIAL).stacksTo(1)));
    public static final Item RAINBOW_PYRITE_NAUTILUS_ARMOR = registerItem("rainbow_pyrite_nautilus_armor", setting -> new Item(setting.nautilusArmor(ModArmorMaterials.RAINBOW_MATERIAL).stacksTo(1)));
    public static final Item TUNGSTEN_NAUTILUS_ARMOR = registerItem("tungsten_nautilus_armor", setting -> new Item(setting.nautilusArmor(ModArmorMaterials.TUNGSTEN_MATERIAL).stacksTo(1).fireResistant()));
    public static final Item ALUMINUM_NAUTILUS_ARMOR = registerItem("aluminum_nautilus_armor", setting -> new Item(setting.nautilusArmor(ModArmorMaterials.ALUMINUM_MATERIAL).stacksTo(1)));
    public static final Item SAPPHIRE_NAUTILUS_ARMOR = registerItem("sapphire_nautilus_armor", setting -> new Item(setting.nautilusArmor(ModArmorMaterials.SAPPHIRE_MATERIAL).stacksTo(1)));
    public static final Item PLATINUM_NAUTILUS_ARMOR = registerItem("platinum_nautilus_armor", setting -> new Item(setting.nautilusArmor(ModArmorMaterials.PLATINUM_MATERIAL).stacksTo(1)));
    public static final Item CAST_STEEL_NAUTILUS_ARMOR = registerItem("cast_steel_nautilus_armor", setting -> new Item(setting.nautilusArmor(ModArmorMaterials.CAST_STEEL_MATERIAL).stacksTo(1)));
    public static final Item NEPHRITE_NAUTILUS_ARMOR = registerItem("nephrite_nautilus_armor", setting -> new Item(setting.nautilusArmor(ModArmorMaterials.NEPHRITE_MATERIAL).stacksTo(1)));
    public static final Item JADEITE_NAUTILUS_ARMOR = registerItem("jadeite_nautilus_armor", setting -> new Item(setting.nautilusArmor(ModArmorMaterials.JADEITE_MATERIAL).stacksTo(1)));
    public static final Item METEORIC_IRON_NAUTILUS_ARMOR = registerItem("meteoric_iron_nautilus_armor", setting -> new Item(setting.nautilusArmor(ModArmorMaterials.METEORIC_IRON_MATERIAL).stacksTo(1)));

    //Casts
    public static final Item INGOT_CAST = registerItem("ingot_cast", setting -> new Item(setting.stacksTo(1)));
    public static final Item PICKAXE_HEAD_CAST = registerItem("pickaxe_head_cast", setting -> new Item(setting.stacksTo(1)));
    public static final Item AXE_HEAD_CAST = registerItem("axe_head_cast", setting -> new Item(setting.stacksTo(1)));
    public static final Item SHOVEL_HEAD_CAST = registerItem("shovel_head_cast", setting -> new Item(setting.stacksTo(1)));
    public static final Item SWORD_HEAD_CAST = registerItem("sword_head_cast", setting -> new Item(setting.stacksTo(1)));
    public static final Item HOE_HEAD_CAST = registerItem("hoe_head_cast", setting -> new Item(setting.stacksTo(1)));
    public static final Item SPEAR_HEAD_CAST = registerItem("spear_head_cast", setting -> new Item(setting.stacksTo(1)));
    public static final Item HELMET_CAST = registerItem("helmet_cast", setting -> new Item(setting.craftRemainder(Items.IRON_HELMET).stacksTo(1)));
    public static final Item CHESTPLATE_CAST = registerItem("chestplate_cast", setting -> new Item(setting.craftRemainder(Items.IRON_CHESTPLATE).stacksTo(1)));
    public static final Item LEGGINGS_CAST = registerItem("leggings_cast", setting -> new Item(setting.craftRemainder(Items.IRON_LEGGINGS).stacksTo(1)));
    public static final Item BOOTS_CAST = registerItem("boots_cast", setting -> new Item(setting.craftRemainder(Items.IRON_BOOTS).stacksTo(1)));

    //Cast Steel Heads
    public static final Item CS_PICKAXE_HEAD = registerItem("cast_steel_pickaxe_head", setting -> new Item(setting.stacksTo(1)));
    public static final Item CS_AXE_HEAD = registerItem("cast_steel_axe_head", setting -> new Item(setting.stacksTo(1)));
    public static final Item CS_SHOVEL_HEAD = registerItem("cast_steel_shovel_head", setting -> new Item(setting.stacksTo(1)));
    public static final Item CS_SWORD_HEAD = registerItem("cast_steel_sword_head", setting -> new Item(setting.stacksTo(1)));
    public static final Item CS_HOE_HEAD = registerItem("cast_steel_hoe_head", setting -> new Item(setting.stacksTo(1)));
    public static final Item CS_SPEAR_HEAD = registerItem("cast_steel_spear_head", setting -> new Item(setting.stacksTo(1)));

    //Meteoric Iron Heads
    public static final Item MI_PICKAXE_HEAD = registerItem("meteoric_iron_pickaxe_head", setting -> new Item(setting.stacksTo(1)));
    public static final Item MI_AXE_HEAD = registerItem("meteoric_iron_axe_head", setting -> new Item(setting.stacksTo(1)));
    public static final Item MI_SHOVEL_HEAD = registerItem("meteoric_iron_shovel_head", setting -> new Item(setting.stacksTo(1)));
    public static final Item MI_SWORD_HEAD = registerItem("meteoric_iron_sword_head", setting -> new Item(setting.stacksTo(1)));
    public static final Item MI_HOE_HEAD = registerItem("meteoric_iron_hoe_head", setting -> new Item(setting.stacksTo(1)));
    public static final Item MI_SPEAR_HEAD = registerItem("meteoric_iron_spear_head", setting -> new Item(setting.stacksTo(1)));

    public static ResourceKey<Item> create(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Houseki.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Houseki.MOD_ID, name)))));
    }

    public static void registerModItems() {
        Houseki.LOGGER.info("Registering ModItems for " + Houseki.MOD_ID);
    }
}