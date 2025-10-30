package net.LunaticPup.LunaticsCreateAdditions.item;


import net.LunaticPup.LunaticsCreateAdditions.LunaticsCreateAddtions;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(LunaticsCreateAddtions.MODID);


    public static final DeferredItem<Item> OILED_PAPER = ITEMS.register("oiled_paper",
            ()-> new Item(new Item.Properties()));

    public static final DeferredItem<Item> TREATED_PAPER = ITEMS.register("treated_paper",
            ()-> new Item(new Item.Properties()));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
