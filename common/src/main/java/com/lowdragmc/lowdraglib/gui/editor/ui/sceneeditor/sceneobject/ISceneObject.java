package com.lowdragmc.lowdraglib.gui.editor.ui.sceneeditor.sceneobject;

import com.lowdragmc.lowdraglib.gui.editor.ui.sceneeditor.data.Transform;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public interface ISceneObject {
    default UUID id() {
        return transform().id();
    }

    Transform transform();

    default void setTransform(Transform transform) {
        transform().set(transform);
    }

    @Nullable
    IScene getScene();

    void setSceneInternal(IScene scene);

    default void setScene(IScene scene) {
        if (getScene() != scene) {
            setSceneInternal(scene);
            children().forEach(child -> child.setScene(scene));
        }
    }

    default void destroy() {
        transform().parent(null);
        Optional.ofNullable(getScene()).ifPresent(scene -> scene.removeSceneObjectInternal(this));
        children().forEach(ISceneObject::destroy);
    }

    default List<ISceneObject> children() {
        return transform().children().stream().map(Transform::sceneObject).collect(Collectors.toList());
    }

    default void onTransformChanged() {}

    default void onChildChanged() {}

    default void onParentChanged() {}

    default void updateTick() {}

    default void updateFrame(float partialTicks) {}

    default void executeAll(Consumer<ISceneObject> consumer) {
        consumer.accept(this);
        children().forEach(child -> child.executeAll(consumer));
    }

    default void executeAll(Consumer<ISceneObject> consumer, @Nullable Consumer<ISceneObject> before, @Nullable Consumer<ISceneObject> after) {
        if (before != null) before.accept(this);
        consumer.accept(this);
        children().forEach(child -> child.executeAll(consumer));
        if (after != null) after.accept(this);
    }

    default void awake() {
        transform().awake();
    }
}
