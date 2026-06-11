package com.marbledhubb.frigidcore.init;

import com.marbledhubb.frigidcore.FrigidCore;
import com.marbledhubb.frigidcore.init.block.DeerSkullBlock;
import com.marbledhubb.frigidcore.init.block.SaltRocksBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, FrigidCore.MODID);

    public static final RegistryObject<Block> SALT_ROCKS = registerBlock("salt_rocks", () ->
            new SaltRocksBlock(BlockBehaviour.Properties.copy(Blocks.SAND).noOcclusion().strength(0.0F).noCollission().instabreak().pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<Block> DEER_SKULL = registerBlock("deer_skull", () ->
            new DeerSkullBlock(BlockBehaviour.Properties.copy(Blocks.BONE_BLOCK).noOcclusion().strength(2.0F).requiresCorrectToolForDrops()));

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        return toReturn;
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
