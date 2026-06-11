package com.marbledhubb.frigidcore.util;

import com.marbledhubb.frigidcore.FrigidCore;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModTags {
    public static class Items {
        public static final TagKey<Item> INSULATED_LEATHER_REPAIR_MATERIALS = tag("insulated_leather_repair_materials");

        private static TagKey<Item> tag(String name) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(FrigidCore.MODID, name));
        }
    }
}
