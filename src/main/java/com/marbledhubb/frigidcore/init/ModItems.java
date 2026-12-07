package com.marbledhubb.frigidcore.init;

import com.marbledhubb.frigidcore.FrigidCore;
import com.marbledhubb.frigidcore.init.block.InsulatedLeatherBootsArmorItem;
import com.marbledhubb.frigidcore.init.block.SnowShoesItem;
import com.marbledhubb.frigidcore.util.ModArmorMaterials;
import net.minecraft.world.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.UUID;

public class ModItems {
    public static DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, FrigidCore.MODID);
    public static final RegistryObject<Item> INSULATED_LEATHER_HELMET = ITEMS.register("insulated_leather_helmet", () -> new ArmorItem(ModArmorMaterials.INSULATED_LEATHER, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> INSULATED_LEATHER_CHESTPLATE = ITEMS.register("insulated_leather_chestplate", () -> new ArmorItem(ModArmorMaterials.INSULATED_LEATHER, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> INSULATED_LEATHER_LEGGINGS = ITEMS.register("insulated_leather_leggings", () -> new ArmorItem(ModArmorMaterials.INSULATED_LEATHER, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> INSULATED_LEATHER_BOOTS = ITEMS.register("insulated_leather_boots", () -> new InsulatedLeatherBootsArmorItem(ModArmorMaterials.INSULATED_LEATHER, ArmorItem.Type.BOOTS, new Item.Properties()));

    //public static final RegistryObject<Item> SNOW_SHOES = ITEMS.register("snow_shoes", () -> new SnowShoesItem(ArmorMaterials.LEATHER, ArmorItem.Type.BOOTS, new Item.Properties(), UUID.fromString("e6c6f492-811e-4278-b9f0-19e1576ee286")));
    public static final RegistryObject<Item> FUR_LINING = ITEMS.register("fur_lining", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SALT_ROCKS = ITEMS.register("salt_rocks", () -> new BlockItem(ModBlocks.SALT_ROCKS.get(), new Item.Properties()));
    public static final RegistryObject<Item> DEER_SKULL = ITEMS.register("deer_skull", () -> new BlockItem(ModBlocks.DEER_SKULL.get(), new Item.Properties().rarity(Rarity.UNCOMMON)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
