package lellson.foodexpansion;

import lellson.foodexpansion.blocks.ChocolateCakeBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class FoodBlocks {
    public static Block CHOCOLATE_CAKE;
    public static Item CHOCOLATE_CAKE_ITEM;

    public static void registerBlock() {
        if (CHOCOLATE_CAKE != null) {
            return;
        }

        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Reference.MODID, "chocolate_cake"));
        CHOCOLATE_CAKE = Registry.register(
                BuiltInRegistries.BLOCK,
                blockKey,
                new ChocolateCakeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CAKE).strength(0.5F).sound(BlockSoundSets.WOOL).setId(blockKey))
        );
    }

    public static void registerItem() {
        if (CHOCOLATE_CAKE_ITEM != null) {
            return;
        }

        registerBlock();
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Reference.MODID, "chocolate_cake"));
        CHOCOLATE_CAKE_ITEM = Registry.register(
                BuiltInRegistries.ITEM,
                itemKey,
                new BlockItem(CHOCOLATE_CAKE, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix())
        );
    }

    public static void init() {
        registerBlock();
        registerItem();
    }
}
