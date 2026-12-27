package lellson.foodexpansion;

import lellson.foodexpansion.config.ModConfig;
import lellson.foodexpansion.crafting.conditions.ConfigEnabledCondition;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.item.ItemEntity;

public class FoodExpansion implements ModInitializer {
    public static FoodExpansion instance;

    @Override
    public void onInitialize() {
        instance = this;

        ModConfig.load();

        FoodExpansionCommon.registerContent();
        ConfigEnabledCondition.register();

        DefaultItemComponentEvents.MODIFY.register(context ->
                FoodItems.increaseStackSizes((item, size) ->
                        context.modify(item, builder -> builder.set(DataComponents.MAX_STACK_SIZE, size))));

        FoodExpansionCommon.registerDrops();

        ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {
            if (!entity.isBaby()) {
                for (Class<?> entityClass : FoodExpansionCommon.DROP_LIST.keySet()) {
                    if (entityClass.isInstance(entity)) {
                        ItemEntity item = FoodExpansionCommon.DROP_LIST.get(entityClass).getDrop(entity);
                        if (item != null) {
                            entity.level().addFreshEntity(item);
                        }
                        break;
                    }
                }
            }
        });
    }
}
