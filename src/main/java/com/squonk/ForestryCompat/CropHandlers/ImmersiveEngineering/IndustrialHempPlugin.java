package com.squonk.ForestryCompat.CropHandlers.ImmersiveEngineering;

import blusunrize.immersiveengineering.common.register.IEBlocks;
import blusunrize.immersiveengineering.common.register.IEItems;
import com.squonk.ForestryCompat.ForestryCompat;
import forestry.api.farming.ForestryFarmTypes;
import forestry.api.plugin.IFarmTypeBuilder;
import forestry.api.plugin.IFarmingRegistration;
import forestry.api.plugin.IForestryPlugin;
import forestry.core.features.CoreItems;
import forestry.farming.logic.farmables.FarmableAgingCrop;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public class IndustrialHempPlugin implements IForestryPlugin {
    @Override
    public ResourceLocation id() {
        return new ResourceLocation(ForestryCompat.MODID, "immersive_engineering_crops");
    }

    @Override
    public void registerFarming(IFarmingRegistration farming) {
        farming.modifyFarmType(ForestryFarmTypes.CROPS, this::addCustomCrops);

        farming.registerFertilizer(CoreItems.FERTILIZER_COMPOUND.get(), 500);
    }

    private void addCustomCrops(IFarmTypeBuilder  builder) {
        builder.addFarmable(new FarmableAgingCrop(
                IEItems.Misc.HEMP_SEEDS.asItem(),
                IEBlocks.Misc.HEMP_PLANT.get(),
                new ItemStack(IEItems.Misc.HEMP_SEEDS.asItem()),
                BlockStateProperties.AGE_4,
                IEBlocks.Misc.HEMP_PLANT.get().getMaxAge(),
                0));
    }
}
