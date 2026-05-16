package com.lowdragmc.lowdraglib.gui.editor.ui.sceneeditor;

import com.lowdragmc.lowdraglib.gui.editor.ui.sceneeditor.data.Ray;
import com.lowdragmc.lowdraglib.gui.editor.ui.sceneeditor.data.Transform;
import com.lowdragmc.lowdraglib.gui.editor.ui.sceneeditor.sceneobject.IScene;
import com.lowdragmc.lowdraglib.gui.editor.ui.sceneeditor.sceneobject.ISceneObject;
import com.lowdragmc.lowdraglib.gui.widget.SceneWidget;
import lombok.Getter;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;
import org.joml.Vector3f;

import javax.annotation.Nullable;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Minimal LDLib 1.20 scene editor bridge for Photon 1.20 editor/runtime objects.
 * Transform gizmo visuals are intentionally deferred; selection/drag behavior used by
 * Photon is provided by Photon's ParticleScenePanel on 1.18.
 */
public class SceneEditorWidget extends SceneWidget implements IScene {
    @Nullable
    protected String screenTips = null;
    protected int tipsDuration = 0;
    @Getter
    protected Map<UUID, ISceneObject> sceneObjects = new LinkedHashMap<>();
    @Getter
    protected int lastMouseX, lastMouseY;
    @Nullable
    protected Transform transformGizmoTarget;

    public SceneEditorWidget(int x, int y, int width, int height, Level world, boolean useFBO) {
        super(x, y, width, height, world, useFBO);
        setRenderFacing(false);
        setRenderSelect(false);
    }

    public SceneEditorWidget(int x, int y, int width, int height, Level world) {
        this(x, y, width, height, world, false);
    }

    public void disableTransformGizmo() {
        transformGizmoTarget = null;
    }

    public void setTransformGizmoTarget(@Nullable Transform transform) {
        transformGizmoTarget = transform;
    }

    @Environment(EnvType.CLIENT)
    public Optional<Ray> getMouseRay() {
        if (renderer == null) return Optional.empty();
        var lastHit = renderer.getLastTraceResult();
        return lastHit == null ? Optional.empty() : Optional.of(Ray.create(toJoml(renderer.getEyePos()), toJoml(lastHit.getLocation())));
    }

    @Environment(EnvType.CLIENT)
    public Ray unProject(int mouseX, int mouseY) {
        if (renderer == null) {
            return new Ray(new Vector3f(), new Vector3f());
        }
        return new Ray(toJoml(renderer.getEyePos()), toJoml(renderer.unProject(mouseX, mouseY)));
    }

    @Environment(EnvType.CLIENT)
    public Vector2f project(Vector3f pos) {
        if (renderer == null) return new Vector2f();
        var window = Minecraft.getInstance().getWindow();
        var result = renderer.project(new com.mojang.math.Vector3f(pos.x, pos.y, pos.z));
        var x = result.x() * window.getGuiScaledWidth() / window.getWidth();
        var y = (window.getHeight() - result.y()) * window.getGuiScaledHeight() / window.getHeight();
        return new Vector2f(x, y);
    }

    public void setScreenTips(String tips) {
        this.screenTips = tips;
        tipsDuration = 20;
    }

    @Override
    @Nullable
    public ISceneObject getSceneObject(UUID uuid) {
        return sceneObjects.get(uuid);
    }

    @Override
    public Collection<ISceneObject> getAllSceneObjects() {
        return sceneObjects.values();
    }

    @Override
    public void addSceneObjectInternal(ISceneObject sceneObject) {
        sceneObject.setScene(this);
        sceneObjects.put(sceneObject.id(), sceneObject);
    }

    @Override
    public void removeSceneObjectInternal(ISceneObject sceneObject) {
        sceneObjects.remove(sceneObject.id(), sceneObject);
    }

    @Override
    @Environment(EnvType.CLIENT)
    public void updateScreen() {
        super.updateScreen();
        if (tipsDuration > 0 && --tipsDuration == 0) {
            screenTips = null;
        }
        for (ISceneObject sceneObject : sceneObjects.values()) {
            sceneObject.executeAll(ISceneObject::updateTick);
        }
    }

    @Override
    @Environment(EnvType.CLIENT)
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        lastMouseX = (int) mouseX;
        lastMouseY = (int) mouseY;
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    @Environment(EnvType.CLIENT)
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        lastMouseX = (int) mouseX;
        lastMouseY = (int) mouseY;
        return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }

    @Override
    @Environment(EnvType.CLIENT)
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        lastMouseX = (int) mouseX;
        lastMouseY = (int) mouseY;
        return super.mouseReleased(mouseX, mouseY, button);
    }

    private static Vector3f toJoml(com.mojang.math.Vector3f vec) {
        return new Vector3f(vec.x(), vec.y(), vec.z());
    }

    private static Vector3f toJoml(Vec3 vec) {
        return new Vector3f((float) vec.x, (float) vec.y, (float) vec.z);
    }
}
