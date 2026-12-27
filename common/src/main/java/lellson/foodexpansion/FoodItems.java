package lellson.foodexpansion;

import lellson.foodexpansion.items.BasicFoodItem;
import lellson.foodexpansion.items.ForbiddenFruitItem;
import lellson.foodexpansion.items.LollipopItem;
import lellson.foodexpansion.items.NetherWartSoupItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Consumable;
import org.apache.logging.log4j.LogManager;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class FoodItems {
    public static final List<Item> ITEMS = new ArrayList<>();

    public static Item JELLY;
    public static Item BACON;
    public static Item COOKED_BACON;
    public static Item FRIED_EGG;
    public static Item BACON_AND_EGG;
    public static Item CARROT_SEED_SOUP;
    public static Item SQUID;
    public static Item COOKED_SQUID;
    public static Item COMPRESSED_FLESH;
    public static Item CHOCOLATE_BAR;
    public static Item SPIDER_SOUP;
    public static Item NETHER_WART_SOUP;
    public static Item CACTUS_FRUIT;
    public static Item HORSE_MEAT;
    public static Item COOKED_HORSE_MEAT;
    public static Item COOKED_MUSHROOM;
    public static Item CARROT_PIE;
    public static Item BAT_WING;
    public static Item COOKED_BAT_WING;
    public static Item BLAZE_CREAM;
    public static Item MELON_SALAD;
    public static Item ROASTED_SEED;
    public static Item DOUGH;
    public static Item WOLF_MEAT;
    public static Item COOKED_WOLF_MEAT;
    public static Item OCELOT_MEAT;
    public static Item COOKED_OCELOT_MEAT;
    public static Item LOLLIPOP;
    public static Item BEETROOT_NOODLES;
    public static Item PARROT_MEAT;
    public static Item COOKED_PARROT_MEAT;
    public static Item LLAMA_MEAT;
    public static Item COOKED_LLAMA_MEAT;
    public static Item POLAR_BEAR_MEAT;
    public static Item COOKED_POLAR_BEAR_MEAT;
    public static Item VEGGIE_STEW;
    public static Item BAT_SOUP;
    public static Item GOLDEN_FEAST;
    public static Item FORBIDDEN_FRUIT;
    public static Item STARVING_FRUIT;

    private static boolean registered;

    public static void init() {
        if (registered) {
            return;
        }
        registered = true;

        JELLY = food("jelly", FoodTypes.JELLY, FoodTypes.JELLY_CONSUMABLE);
        BACON = food("bacon", FoodTypes.BACON, FoodTypes.FAST);
        COOKED_BACON = food("cooked_bacon", FoodTypes.COOKED_BACON, FoodTypes.FAST);
        FRIED_EGG = food("fried_egg", FoodTypes.FRIED_EGG);
        BACON_AND_EGG = food("bacon_and_egg", FoodTypes.BACON_AND_EGG);
        CARROT_SEED_SOUP = soup("carrot_seed_soup", FoodTypes.CARROT_SEED_SOUP);
        SQUID = food("squid", FoodTypes.SQUID);
        COOKED_SQUID = food("cooked_squid", FoodTypes.COOKED_SQUID);
        COMPRESSED_FLESH = food("compressed_flesh", FoodTypes.COMPRESSED_FLESH);
        CHOCOLATE_BAR = food("chocolate_bar", FoodTypes.CHOCOLATE_BAR);
        SPIDER_SOUP = soup("spider_soup", FoodTypes.SPIDER_SOUP, FoodTypes.SPIDER_SOUP_CONSUMABLE);
        NETHER_WART_SOUP = register("nether_wart_soup", NetherWartSoupItem::new, soupProps(FoodTypes.NETHER_WART_SOUP));
        CACTUS_FRUIT = food("cactus_fruit", FoodTypes.CACTUS_FRUIT);
        HORSE_MEAT = food("horse_meat", FoodTypes.HORSE_MEAT);
        COOKED_HORSE_MEAT = food("cooked_horse_meat", FoodTypes.COOKED_HORSE_MEAT);
        COOKED_MUSHROOM = food("cooked_mushroom", FoodTypes.COOKED_MUSHROOM);
        CARROT_PIE = food("carrot_pie", FoodTypes.CARROT_PIE);
        BAT_WING = food("bat_wing", FoodTypes.BAT_WING, FoodTypes.BAT_WING_CONSUMABLE);
        COOKED_BAT_WING = food("cooked_bat_wing", FoodTypes.COOKED_BAT_WING, FoodTypes.COOKED_BAT_WING_CONSUMABLE);
        BLAZE_CREAM = soup("blaze_cream", FoodTypes.BLAZE_CREAM, FoodTypes.BLAZE_CREAM_CONSUMABLE);
        MELON_SALAD = soup("melon_salad", FoodTypes.MELON_SALAD);
        ROASTED_SEED = food("roasted_seed", FoodTypes.ROASTED_SEED);
        DOUGH = register("dough", Item::new, new Item.Properties());
        WOLF_MEAT = food("wolf_meat", FoodTypes.WOLF_MEAT);
        COOKED_WOLF_MEAT = food("cooked_wolf_meat", FoodTypes.COOKED_WOLF_MEAT);
        OCELOT_MEAT = food("ocelot_meat", FoodTypes.OCELOT_MEAT);
        COOKED_OCELOT_MEAT = food("cooked_ocelot_meat", FoodTypes.COOKED_OCELOT_MEAT);
        LOLLIPOP = register("lollipop", LollipopItem::new, new Item.Properties().food(FoodTypes.LOLLIPOP));
        BEETROOT_NOODLES = soup("beetroot_noodles", FoodTypes.BEETROOT_NOODLES);
        PARROT_MEAT = food("parrot_meat", FoodTypes.PARROT_MEAT);
        COOKED_PARROT_MEAT = food("cooked_parrot_meat", FoodTypes.COOKED_PARROT_MEAT);
        LLAMA_MEAT = food("llama_meat", FoodTypes.LLAMA_MEAT);
        COOKED_LLAMA_MEAT = food("cooked_llama_meat", FoodTypes.COOKED_LLAMA_MEAT);
        POLAR_BEAR_MEAT = food("polar_bear_meat", FoodTypes.POLAR_BEAR_MEAT);
        COOKED_POLAR_BEAR_MEAT = food("cooked_polar_bear_meat", FoodTypes.COOKED_POLAR_BEAR_MEAT);
        VEGGIE_STEW = soup("veggie_stew", FoodTypes.VEGGIE_STEW);
        BAT_SOUP = soup("bat_soup", FoodTypes.BAT_SOUP, FoodTypes.BAT_SOUP_CONSUMABLE);
        GOLDEN_FEAST = food("golden_feast", FoodTypes.GOLDEN_FEAST, FoodTypes.GOLDEN_FEAST_CONSUMABLE);
        FORBIDDEN_FRUIT = register("forbidden_fruit", p -> new ForbiddenFruitItem(p, true), new Item.Properties());
        STARVING_FRUIT = register("starving_fruit", p -> new ForbiddenFruitItem(p, false), new Item.Properties());
        FoodBlocks.registerItem();
    }

    private static Item food(String name, FoodProperties food) {
        return register(name, BasicFoodItem::new, new Item.Properties().food(food));
    }

    private static Item food(String name, FoodProperties food, Consumable consumable) {
        return register(name, BasicFoodItem::new, new Item.Properties().food(food, consumable));
    }

    private static Item soup(String name, FoodProperties food) {
        return register(name, BasicFoodItem::new, soupProps(food));
    }

    private static Item soup(String name, FoodProperties food, Consumable consumable) {
        return register(name, BasicFoodItem::new, soupProps(food, consumable));
    }

    private static Item.Properties soupProps(FoodProperties food) {
        return new Item.Properties().food(food).stacksTo(1).usingConvertsTo(Items.BOWL);
    }

    private static Item.Properties soupProps(FoodProperties food, Consumable consumable) {
        return new Item.Properties().food(food, consumable).stacksTo(1).usingConvertsTo(Items.BOWL);
    }

    public static <T extends Item> T register(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Reference.MODID, name));
        T item = itemFactory.apply(settings.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        ITEMS.add(item);
        return item;
    }

    public static void increaseStackSizes(BiConsumer<Item, Integer> modifier) {
        if (FoodExpansionConfig.bowlStackSizeItems == null) {
            return;
        }
        for (String s : FoodExpansionConfig.bowlStackSizeItems) {
            Item item = BuiltInRegistries.ITEM.getValue(Identifier.parse(s));
            if (item != null && item != Items.AIR) {
                LogManager.getLogger(Reference.MODID).info("Food Expansion (Reborn): Increasing stack of " + s + "...");
                modifier.accept(item, 64);
            } else {
                LogManager.getLogger(Reference.MODID).warn("Food Expansion (Reborn): Couldn't increase stack size. " + s + " is not a valid item!");
            }
        }
    }

}
