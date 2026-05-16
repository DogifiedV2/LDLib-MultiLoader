package com.lowdragmc.lowdraglib.gui.editor.ui.sceneeditor.data;

import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/** A ray that represents a line from start position to end position. */
public record Ray(Vector3f startPos, Vector3f endPos) {
    public static Ray create(Vector3f startPos, Vector3f endPos) {
        return new Ray(startPos, endPos);
    }

    public static Ray create(Vector3f startPos, Vector3f direction, float length) {
        return new Ray(startPos, startPos.add(direction.normalize().mul(length, new Vector3f()), new Vector3f()));
    }

    public static Ray createInfinite(Vector3f startPos, Vector3f direction) {
        return new Ray(startPos, startPos.add(direction.normalize().mul(100, new Vector3f()), new Vector3f()));
    }

    public Vector3f getDirection() {
        return endPos.sub(startPos, new Vector3f());
    }

    public Vector3f getPoint(float t) {
        return startPos.add(getDirection().mul(t, new Vector3f()), new Vector3f());
    }

    public Ray toInfinite() {
        return createInfinite(startPos, getDirection());
    }

    public Ray transform(Matrix4f transform) {
        return new Ray(transform.transformPosition(startPos, new Vector3f()), transform.transformPosition(endPos, new Vector3f()));
    }

    public Ray worldToLocal(Transform transform) {
        return transform(transform.worldToLocalMatrix());
    }

    public Ray localToWorld(Transform transform) {
        return transform(transform.localToWorldMatrix());
    }

    public BlockHitResult clip(VoxelShape shape) {
        return shape.clip(new Vec3(startPos.x, startPos.y, startPos.z), new Vec3(endPos.x, endPos.y, endPos.z), BlockPos.ZERO);
    }
}
