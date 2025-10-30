package net.LunaticPup.LunaticsCreateAdditions;

import net.LunaticPup.LunaticsCreateAdditions.block.ModBlocks;
import net.LunaticPup.LunaticsCreateAdditions.fluid.ModFluids;
import net.LunaticPup.LunaticsCreateAdditions.item.ModItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.ItemLike;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.LunaticPup.LunaticsCreateAdditions.fluid.ModFluids;

@Mod(LunaticsCreateAddtions.MODID)
public class LunaticsCreateAddtions {
    public static final String MODID = "lunaticscreateadditions";
    public static final Logger LOGGER = LogUtils.getLogger();

    public LunaticsCreateAddtions(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        NeoForge.EVENT_BUS.register(this);
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        modEventBus.addListener(this::addCreative);
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        ModFluids.register(modEventBus);
    }
    public static ResourceLocation rl(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);

    }

    private void commonSetup(FMLCommonSetupEvent event) {
    }
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.OILED_PAPER);
            event.accept(ModItems.TREATED_PAPER);
        }
        if(event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept((ItemLike) ModFluids.SEED_OIL_BUCKET);
        }
    }


    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }
}
