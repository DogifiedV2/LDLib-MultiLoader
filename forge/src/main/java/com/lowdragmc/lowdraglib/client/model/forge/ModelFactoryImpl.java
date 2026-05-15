package com.lowdragmc.lowdraglib.client.model.forge;

import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraftforge.client.model.ForgeModelBakery;

/**
 * @author KilaBash
 * @date 2023/2/8
 * @implNote ModelFactoryImpl
 */
public class ModelFactoryImpl {
    public static ModelBakery getModeBakery() {
        return ForgeModelBakery.instance();
    }

    public static UnbakedModel getLDLibModel(UnbakedModel vanilla) {
        return vanilla;
    }

}
