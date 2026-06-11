package com.marbledhubb.frigidcore.init.block;

import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.Multimap;
import com.marbledhubb.frigidcore.init.ModItems;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.extensions.IForgeItem;

import java.util.UUID;

public class SnowShoesItem extends ArmorItem implements IForgeItem {
    private final UUID itemUUID;

    public SnowShoesItem(ArmorMaterial material, Type type, Properties properties, UUID itemUUID) {
        super(material, type, properties);
        this.itemUUID = itemUUID;
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getAttributeModifiers(EquipmentSlot slot, ItemStack stack) {
        Multimap<Attribute, AttributeModifier> map = LinkedHashMultimap.create();
        if (slot == EquipmentSlot.FEET) {
            map.put(Attributes.ARMOR, new AttributeModifier(itemUUID, "name", 1, AttributeModifier.Operation.ADDITION));
            map.put(Attributes.MOVEMENT_SPEED, new AttributeModifier(itemUUID, "name", 0.025, AttributeModifier.Operation.ADDITION));
        }
        return map;
    }

    @Override
    public boolean canWalkOnPowderedSnow(ItemStack stack, LivingEntity wearer) {
        return false; //stack.is(ModItems.SNOW_SHOES.get());
    }
}
