package lellson.foodexpansion;

import lellson.foodexpansion.config.ConfigHelper;
import lellson.foodexpansion.config.ConfigHolder;
import lellson.foodexpansion.crafting.conditions.ConfigEnabledCondition;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(Reference.MODID)
public class FoodExpansion {
    public static FoodExpansion instance;

    public FoodExpansion(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;

        modContainer.registerConfig(ModConfig.Type.LOCAL, ConfigHolder.COMMON_SPEC);

        modEventBus.addListener(this::onCommonSetup);
        modEventBus.addListener(this::onModifyDefaultComponents);
    }

    private void onCommonSetup(final FMLCommonSetupEvent event) {
        FoodExpansionCommon.registerDrops();
    }

    private void onModifyDefaultComponents(final ModifyDefaultComponentsEvent event) {
        FoodItems.increaseStackSizes((item, size) ->
                event.modify(item, (components, context, modifiedItem) -> components.set(DataComponents.MAX_STACK_SIZE, size)));
    }

    @EventBusSubscriber(modid = Reference.MODID)
    public static class ModEvents {
        @SubscribeEvent
        public static void onModConfig(final ModConfigEvent event) {
            final ModConfig config = event.getConfig();
            if (config.getSpec() == ConfigHolder.COMMON_SPEC) {
                ConfigHelper.bakeCommon(config);
            }
        }

        @SubscribeEvent
        public static void register(final RegisterEvent event) {
            if (event.getRegistryKey().equals(Registries.BLOCK)) {
                FoodBlocks.registerBlock();
            } else if (event.getRegistryKey().equals(Registries.ITEM)) {
                FoodItems.init();
            } else if (event.getRegistryKey().equals(Registries.CREATIVE_MODE_TAB)) {
                FoodTabs.init();
            }

            event.register(NeoForgeRegistries.Keys.CONDITION_CODECS, helper ->
                    helper.register(Identifier.fromNamespaceAndPath(Reference.MODID, "config_enabled"), ConfigEnabledCondition.CODEC));
        }
    }

    @EventBusSubscriber(modid = Reference.MODID)
    public static class ForgeEvents {
        @SubscribeEvent
        public static void onLivingDrops(final LivingDropsEvent event) {
            if (!event.getEntity().isBaby()) {
                for (Class<?> entityClass : FoodExpansionCommon.DROP_LIST.keySet()) {
                    if (entityClass.isInstance(event.getEntity())) {
                        ItemEntity item = FoodExpansionCommon.DROP_LIST.get(entityClass).getDrop(event.getEntity());
                        if (item != null) {
                            event.getDrops().add(item);
                        }
                        break;
                    }
                }
            }
        }

        @SubscribeEvent
        public static void onLivingEntityUseItem(LivingEntityUseItemEvent.Finish event) {
            if (event.getEntity() instanceof Player player) {
                ItemStack result = FoodExpansionCommon.handleBowlStackFinish(player, event.getItem(), event.getResultStack());
                event.setResultStack(result);
            }
        }
    }
}
