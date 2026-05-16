package com.lowdragmc.lowdraglib.gui.editor.ui.sceneeditor.sceneobject;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.MultiBufferSource;

public interface ISceneRendering extends ISceneObject {
    @Environment(EnvType.CLIENT)
    default void preDraw(float partialTicks) {}

    @Environment(EnvType.CLIENT)
    default void postDraw(float partialTicks) {}

    @Environment(EnvType.CLIENT)
    default void draw(PoseStack poseStack, MultiBufferSource bufferSource, float partialTicks) {
        drawInternal(poseStack, bufferSource, partialTicks);
    }

    @Environment(EnvType.CLIENT)
    void drawInternal(PoseStack poseStack, MultiBufferSource bufferSource, float partialTicks);
}
