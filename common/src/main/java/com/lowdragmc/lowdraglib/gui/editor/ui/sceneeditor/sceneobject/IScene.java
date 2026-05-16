package com.lowdragmc.lowdraglib.gui.editor.ui.sceneeditor.sceneobject;

import javax.annotation.Nullable;
import java.util.Collection;
import java.util.UUID;

public interface IScene {
    @Nullable
    ISceneObject getSceneObject(UUID uuid);

    Collection<ISceneObject> getAllSceneObjects();

    default void addSceneObject(ISceneObject sceneObject) {
        sceneObject.destroy();
        sceneObject.transform().parent(null);
        addSceneObjectInternal(sceneObject);
    }

    default void removeSceneObject(ISceneObject sceneObject) {
        sceneObject.destroy();
    }

    void addSceneObjectInternal(ISceneObject sceneObject);

    void removeSceneObjectInternal(ISceneObject sceneObject);

    default void awake() {
        for (var sceneObject : getAllSceneObjects()) {
            sceneObject.awake();
        }
    }
}
