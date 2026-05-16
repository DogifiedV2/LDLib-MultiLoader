package com.lowdragmc.lowdraglib.gui.editor.ui.sceneeditor.sceneobject;

import com.lowdragmc.lowdraglib.gui.editor.ui.sceneeditor.data.Ray;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import javax.annotation.Nullable;

@Environment(EnvType.CLIENT)
public interface ISceneInteractable extends ISceneObject {
    default VoxelShape getCollisionShape() {
        return Shapes.empty();
    }

    @Nullable
    default BlockHitResult clip(Ray ray, boolean transform) {
        if (transform) {
            ray = ray.worldToLocal(transform());
        }
        return ray.clip(getCollisionShape());
    }

    default BlockHitResult clip(Ray ray) {
        return clip(ray, true);
    }

    default boolean isCollide(Ray ray) {
        return clip(ray) != null;
    }

    default boolean onMouseClick(Ray mouseRay) {
        return false;
    }

    default void onMouseRelease(Ray mouseRay) {}

    default void onMouseDrag(Ray mouseRay) {}
}
