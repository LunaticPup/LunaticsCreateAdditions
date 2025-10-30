package net.LunaticPup.LunaticsCreateAdditions.fluid;

import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.BaseFlowingFluid.Properties;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.LunaticPup.LunaticsCreateAdditions.LunaticsCreateAddtions;

public class ModFluids {
    public static final DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, LunaticsCreateAddtions.MODID);
    public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(BuiltInRegistries.FLUID, LunaticsCreateAddtions.MODID);
    public static final DeferredRegister<Item> BUCKETS = DeferredRegister.createItems(LunaticsCreateAddtions.MODID);
    public static final DeferredRegister<Block> SOURCEBLOCKS = DeferredRegister.createBlocks(LunaticsCreateAddtions.MODID);

    public static final DeferredHolder<FluidType, FluidType> SEED_OIL_TYPE = FLUID_TYPES.register("seed_oil",
            () -> new FluidType(FluidType.Properties.create()));

    public static final DeferredHolder<Fluid, FlowingFluid> SEED_OIL_SOURCE = FLUIDS.register("seed_oil_still",
            () -> new BaseFlowingFluid.Source(liquidProperties()));
    public static final DeferredHolder<Fluid, FlowingFluid> SEED_OIL_FLOWING = FLUIDS.register("seed_oil_flow",
            () -> new BaseFlowingFluid.Flowing(liquidProperties()));

    public static final DeferredHolder<Item, BucketItem> SEED_OIL_BUCKET = BUCKETS.register("seed_oil_bucket",
            () -> new BucketItem(SEED_OIL_SOURCE.get(), new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));

    public static final DeferredHolder<Block, LiquidBlock> SEED_OIL_BLOCK = SOURCEBLOCKS.register("seed_oil_block",
            () -> new LiquidBlock(SEED_OIL_SOURCE.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.WATER)));

    public static void register(IEventBus modbus) {
        FLUID_TYPES.register(modbus);
        FLUIDS.register(modbus);
        BUCKETS.register(modbus);
        SOURCEBLOCKS.register(modbus);
        modbus.addListener(ModFluids::clientExt);
    }

    private static final IClientFluidTypeExtensions liquidExt = new IClientFluidTypeExtensions() {
        @Override
        public ResourceLocation getStillTexture() {
            return LunaticsCreateAddtions.rl("block/seed_oil_still");
        }

        @Override
        public ResourceLocation getFlowingTexture() {
            return LunaticsCreateAddtions.rl("block/seed_oil_flow");
        }

        @Override
        public ResourceLocation getRenderOverlayTexture(Minecraft mc) {
            return LunaticsCreateAddtions.rl("textures/misc/seed_oil_overlay.png");
        }
    };

    private static void clientExt(RegisterClientExtensionsEvent event) {
        event.registerFluidType(liquidExt, SEED_OIL_TYPE.get());
    }

    private static Properties liquidProperties() {
        return new Properties(SEED_OIL_TYPE, SEED_OIL_SOURCE, SEED_OIL_FLOWING).bucket(SEED_OIL_BUCKET).block(SEED_OIL_BLOCK);
    }
}
