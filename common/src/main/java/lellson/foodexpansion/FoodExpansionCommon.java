package lellson.foodexpansion;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Prediction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ambient.Bat;
import net.minecraft.world.entity.animal.equine.Horse;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.world.entity.animal.feline.Ocelot;
import net.minecraft.world.entity.animal.parrot.Parrot;
import net.minecraft.world.entity.animal.polarbear.PolarBear;
import net.minecraft.world.entity.animal.squid.Squid;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.HashMap;
import java.util.Map;

public final class FoodExpansionCommon {
    public static final Map<Class<?>, Drop> DROP_LIST = new HashMap<>();

    private FoodExpansionCommon() {
    }

    public static void registerContent() {
        FoodBlocks.registerBlock();
        FoodItems.init();
        FoodTabs.init();
    }

    public static void registerDrops() {
        DROP_LIST.clear();
        addDrop(FoodExpansionConfig.disableSquidDrop, Squid.class, FoodItems.SQUID, FoodItems.COOKED_SQUID, 2);
        addDrop(FoodExpansionConfig.disableHorseMeatDrop, Horse.class, FoodItems.HORSE_MEAT, FoodItems.COOKED_HORSE_MEAT, 3, true);
        addDrop(FoodExpansionConfig.disableBatWingDrop, Bat.class, FoodItems.BAT_WING, FoodItems.COOKED_BAT_WING, 1);
        addDrop(FoodExpansionConfig.disableWolfMeatDrop, Wolf.class, FoodItems.WOLF_MEAT, FoodItems.COOKED_WOLF_MEAT, 2, true);
        addDrop(FoodExpansionConfig.disableOcelotMeatDrop, Ocelot.class, FoodItems.OCELOT_MEAT, FoodItems.COOKED_OCELOT_MEAT, 1, true);
        addDrop(FoodExpansionConfig.disableParrotMeatDrop, Parrot.class, FoodItems.PARROT_MEAT, FoodItems.COOKED_PARROT_MEAT, 1, true);
        addDrop(FoodExpansionConfig.disableLlamaMeatDrop, Llama.class, FoodItems.LLAMA_MEAT, FoodItems.COOKED_LLAMA_MEAT, 2, true);
        addDrop(FoodExpansionConfig.disablePolarBearMeatDrop, PolarBear.class, FoodItems.POLAR_BEAR_MEAT, FoodItems.COOKED_POLAR_BEAR_MEAT, 3, true);
    }

    private static void addDrop(boolean cfgDisable, Class<?> entityClass, Item uncooked, Item cooked, int maxDropAmount) {
        addDrop(cfgDisable, entityClass, uncooked, cooked, maxDropAmount, false);
    }

    private static void addDrop(boolean cfgDisable, Class<?> entityClass, Item uncooked, Item cooked, int maxDropAmount, boolean alwaysDrop) {
        DROP_LIST.put(entityClass, new Drop(cfgDisable, uncooked, cooked, maxDropAmount, alwaysDrop));
    }

    public static boolean isBowl(Item item) {
        if (FoodExpansionConfig.bowlStackSizeItems == null) {
            return false;
        }
        for (String s : FoodExpansionConfig.bowlStackSizeItems) {
            Item bowl = BuiltInRegistries.ITEM.getValue(Identifier.parse(s));
            if (bowl != null && bowl.equals(item)) {
                return true;
            }
        }
        return false;
    }

    public static ItemStack handleBowlStackFinish(Player player, ItemStack usedBeforeFinish, ItemStack result) {
        if (isBowl(usedBeforeFinish.getItem()) && !player.isCreative()) {
            ItemStack remaining = usedBeforeFinish.copy();
            remaining.setCount(remaining.getCount() - 1);
            if (remaining.isEmpty()) {
                return result;
            } else if (!player.getInventory().add(result.copy())) {
                player.drop(result, false, Prediction.SERVER_ONLY);
            }
            return remaining;
        }
        return result;
    }

    public static boolean isConfigEnabled(String configKey) {
        try {
            return !FoodExpansionConfig.class.getField(configKey).getBoolean(null);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            return false;
        }
    }

    public static class Drop {
        public boolean cfgDisable, alwaysDrop;
        public Item uncooked, cooked;
        public int maxDropAmount;

        public Drop(boolean cfgDisable, Item uncooked, Item cooked, int maxDropAmount, boolean alwaysDrop) {
            this.cfgDisable = cfgDisable;
            this.uncooked = uncooked;
            this.cooked = cooked;
            this.maxDropAmount = maxDropAmount;
            this.alwaysDrop = alwaysDrop;
        }

        public ItemEntity getDrop(LivingEntity entity) {
            if (!cfgDisable) {
                int count = alwaysDrop ? entity.level().getRandom().nextInt(maxDropAmount) + 1 : entity.level().getRandom().nextInt(maxDropAmount + 1);
                if (count > 0) {
                    return new ItemEntity(entity.level(), entity.position().x, entity.position().y + 0.5D, entity.position().z, new ItemStack(entity.isOnFire() ? cooked : uncooked, count));
                }
            }
            return null;
        }
    }
}
