package com.lowdragmc.lowdraglib.side.fluid.forge;

import com.lowdragmc.lowdraglib.side.fluid.FluidStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fluids.FluidAttributes;

import javax.annotation.Nullable;

/**
 * @author KilaBash
 * @date 2023/2/10
 * @implNote FluidHelper
 */
public class FluidHelperImpl {

    public static net.minecraftforge.fluids.FluidStack toFluidStack(FluidStack fluidStack) {
        return new net.minecraftforge.fluids.FluidStack(fluidStack.getFluid(), (int) Math.min(fluidStack.getAmount(), Integer.MAX_VALUE), fluidStack.getTag());
    }

    public static FluidStack toFluidStack(net.minecraftforge.fluids.FluidStack fluidStack) {
        return FluidStack.create(fluidStack.getFluid(), fluidStack.getAmount(), fluidStack.getTag());
    }

    public static long getBucket() {
        return FluidAttributes.BUCKET_VOLUME;
    }

    public static int getColor(FluidStack fluidStack) {
        return fluidStack.getFluid().getAttributes().getColor(toFluidStack(fluidStack));
    }

    @Nullable
    @OnlyIn(Dist.CLIENT)
    public static TextureAtlasSprite getStillTexture(FluidStack fluidStack) {
        var texture = fluidStack.getFluid().getAttributes().getStillTexture(toFluidStack(fluidStack));
        return texture == null ? null : Minecraft.getInstance().getTextureAtlas(InventoryMenu.BLOCK_ATLAS).apply(texture);
    }

    public static Component getDisplayName(FluidStack fluidStack) {
        return fluidStack.getFluid().getAttributes().getDisplayName(toFluidStack(fluidStack));
    }

    public static int getTemperature(FluidStack fluidStack) {
        return fluidStack.getFluid().getAttributes().getTemperature(toFluidStack(fluidStack));
    }

    public static boolean isLighterThanAir(FluidStack fluidStack) {
        return fluidStack.getFluid().getAttributes().isLighterThanAir();
    }

    public static boolean canBePlacedInWorld(FluidStack fluidStack, BlockAndTintGetter level, BlockPos pos) {
        return fluidStack.getFluid().getAttributes().canBePlacedInWorld(level, pos, toFluidStack(fluidStack));
    }

    public static boolean doesVaporize(FluidStack fluidStack, Level level, BlockPos pos) {
        return fluidStack.getFluid().getAttributes().doesVaporize(level, pos, toFluidStack(fluidStack));
    }

    public static SoundEvent getEmptySound(FluidStack fluidStack) {
        return fluidStack.getFluid().getAttributes().getEmptySound(toFluidStack(fluidStack));
    }

    public static SoundEvent getFillSound(FluidStack fluidStack) {
        return fluidStack.getFluid().getAttributes().getFillSound(toFluidStack(fluidStack));
    }

    public static Object toRealFluidStack(FluidStack fluidStack) {
        return toFluidStack(fluidStack);
    }

    public static String getUnit() {
        return "mB";
    }
}
