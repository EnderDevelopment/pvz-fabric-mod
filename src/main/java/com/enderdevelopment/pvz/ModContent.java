package com.enderdevelopment.pvz;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class ModContent {
    public static final Item SUN = registerItem("sun", new Item.Properties());
    public static final Item SUNFLOWER_SEED_PACKET = registerItem("sunflower_seed_packet", new Item.Properties());
    public static final Item PEASHOOTER_SEED_PACKET = registerItem("peashooter_seed_packet", new Item.Properties());
    public static final Item WALLNUT_SEED_PACKET = registerItem("wallnut_seed_packet", new Item.Properties());

    public static final Block LAWN_TURF = registerBlock("lawn_turf", BlockBehaviour.Properties.of().strength(0.8f));
    public static final Block SUNFLOWER = registerBlock("sunflower", BlockBehaviour.Properties.of().noOcclusion().strength(0.2f));
    public static final Block PEASHOOTER = registerBlock("peashooter", BlockBehaviour.Properties.of().noOcclusion().strength(0.2f));
    public static final Block WALLNUT = registerBlock("wallnut", BlockBehaviour.Properties.of().noOcclusion().strength(1.5f));

    private ModContent() {}

    private static Item registerItem(String name, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(PvzMod.MOD_ID, name));
        return Registry.register(BuiltInRegistries.ITEM, key, new Item(properties.setId(key)));
    }

    private static Block registerBlock(String name, BlockBehaviour.Properties properties) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(PvzMod.MOD_ID, name));
        Block block = Registry.register(BuiltInRegistries.BLOCK, key, new Block(properties.setId(key)));
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(PvzMod.MOD_ID, name));
        Registry.register(BuiltInRegistries.ITEM, itemKey, new BlockItem(block, new Item.Properties().setId(itemKey)));
        return block;
    }

    public static void init() {
        CreativeModeTab tab = CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
                .title(net.minecraft.network.chat.Component.literal("PvZ"))
                .icon(() -> new ItemStack(SUNFLOWER_SEED_PACKET)).displayItems((parameters, output) -> {
                    output.accept(SUN);
                    output.accept(SUNFLOWER_SEED_PACKET);
                    output.accept(PEASHOOTER_SEED_PACKET);
                    output.accept(WALLNUT_SEED_PACKET);
                    output.accept(LAWN_TURF);
                    output.accept(SUNFLOWER);
                    output.accept(PEASHOOTER);
                    output.accept(WALLNUT);
                }).build();
        ResourceKey<CreativeModeTab> key = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(PvzMod.MOD_ID, "pvz"));
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, key, tab);
    }
}
