package net.gitcat.sturdystrings.item;

import java.util.function.Function;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.gitcat.sturdystrings.SturdyStrings;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public class ModItems {

    // Upgrade templates

    public static final Item FIREWORK_LAUNCHER_UPGRADE = registerItem("firework_launcher_upgrade", Item::new);
    public static final Item AUTOMATIC_GEAR_UPGRADE = registerItem("automatic_gear_upgrade", Item::new);
    public static final Item TRICKSHOT_UPGRADE = registerItem("trickshot_upgrade", Item::new);
    public static final Item POTION_MIST_UPGRADE = registerItem("potion_mist_upgrade", Item::new);

    public static final Item SCOPE_UPGRADE = registerItem("scope_upgrade", Item::new);
    public static final Item SPRING_ACTION_UPGRADE = registerItem("spring_action_upgrade", Item::new);

    public static final Item GRAPPLE_TIP_UPGRADE = registerItem("grapple_tip_upgrade", Item::new);
    public static final Item DISARM_TIP_UPGRADE = registerItem("disarm_tip_upgrade", Item::new);



    // ...

    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(
            BuiltInRegistries.ITEM, 
            Identifier.fromNamespaceAndPath(SturdyStrings.MOD_ID, name),
            function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(SturdyStrings.MOD_ID, name))))
        );
    }

    public static void registerModItems() {
        SturdyStrings.LOGGER.info("Registering items for " + SturdyStrings.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> { output.accept(FIREWORK_LAUNCHER_UPGRADE); });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> { output.accept(AUTOMATIC_GEAR_UPGRADE); });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> { output.accept(TRICKSHOT_UPGRADE); });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> { output.accept(POTION_MIST_UPGRADE); });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> { output.accept(SCOPE_UPGRADE); });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> { output.accept(SPRING_ACTION_UPGRADE); });
        
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> { output.accept(GRAPPLE_TIP_UPGRADE); });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> { output.accept(DISARM_TIP_UPGRADE); });
    }
}
