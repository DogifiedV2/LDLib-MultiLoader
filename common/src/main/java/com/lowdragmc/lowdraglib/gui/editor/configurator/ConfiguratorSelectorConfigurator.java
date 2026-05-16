package com.lowdragmc.lowdraglib.gui.editor.configurator;

import com.lowdragmc.lowdraglib.gui.editor.ColorPattern;
import com.lowdragmc.lowdraglib.gui.texture.GuiTextureGroup;
import com.lowdragmc.lowdraglib.gui.widget.SelectorWidget;
import lombok.Getter;
import lombok.Setter;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/**
 * LDLib 1.20 selector configurator bridge for the Photon 1.20 editor port.
 * Adapted to the 1.18 widget/render stack while keeping the 1.20 behavior/API.
 */
public class ConfiguratorSelectorConfigurator<T> extends ConfiguratorGroup {

    protected BiConsumer<T, ConfiguratorSelectorConfigurator<T>> configuratorBuilder;
    protected List<T> candidates;
    protected Function<T, String> mapping;
    @Getter
    protected SelectorWidget selector;

    @Setter
    protected int max = 5;
    @Setter
    protected boolean isUp = true;

    protected boolean forceUpdate;
    @Nullable
    protected T value;
    @Nonnull
    protected T defaultValue;
    @Setter
    protected Consumer<T> onUpdate;
    @Setter
    protected Supplier<T> supplier;
    @Getter
    @Setter
    @Nullable
    protected Supplier<List<T>> candidateSupplier;

    public ConfiguratorSelectorConfigurator(String name, boolean isCollapse,
                                            Supplier<T> supplier,
                                            Consumer<T> onUpdate,
                                            @Nonnull T defaultValue,
                                            boolean forceUpdate,
                                            List<T> candidates,
                                            Function<T, String> mapping,
                                            BiConsumer<T, ConfiguratorSelectorConfigurator<T>> configuratorBuilder) {
        super(name, isCollapse);
        this.supplier = supplier;
        this.onUpdate = onUpdate;
        this.defaultValue = defaultValue;
        this.forceUpdate = forceUpdate;
        this.value = supplier.get();
        this.candidates = candidates;
        this.mapping = mapping;
        this.configuratorBuilder = configuratorBuilder;
    }

    protected void updateValue() {
        if (onUpdate != null) {
            onUpdate.accept(value);
        }
        notifyChanges();
    }

    protected void onValueUpdate(T newValue) {
        if (newValue == null) newValue = defaultValue;
        if (newValue.equals(value)) return;
        value = newValue;
        selector.setValue(mapping.apply(newValue));
        rebuildChildConfigurators();
    }

    protected void rebuildChildConfigurators() {
        removeAllConfigurators();
        if (configuratorBuilder != null) {
            configuratorBuilder.accept(value, this);
        }
        computeLayout();
    }

    @Override
    public void updateScreen() {
        super.updateScreen();
        if (forceUpdate) {
            onValueUpdate(supplier.get());
        }
    }

    @Override
    public void init(int width) {
        var nameMap = new HashMap<String, T>();
        for (T candidate : candidates) {
            nameMap.put(mapping.apply(candidate), candidate);
        }
        addWidget(selector = new SelectorWidget(leftWidth + 13, 2, width - leftWidth - 3 - rightWidth - 13, 10,
                candidates.stream().map(mapping).collect(Collectors.toList()), -1)
                .setOnChanged(s -> {
                    value = nameMap.get(s);
                    updateValue();
                    rebuildChildConfigurators();
                })
                .setMaxCount(max)
                .setIsUp(isUp)
                .setButtonBackground(ColorPattern.T_GRAY.rectTexture().setRadius(5))
                .setBackground(new GuiTextureGroup(ColorPattern.BLACK.rectTexture(), ColorPattern.GRAY.borderTexture(1)))
                .setValue(mapping.apply(value))
        );
        if (candidateSupplier != null) {
            selector.setCandidatesSupplier(() -> {
                var list = candidateSupplier.get();
                candidates = list;
                nameMap.clear();
                for (T candidate : candidates) {
                    nameMap.put(mapping.apply(candidate), candidate);
                }
                return list.stream().map(mapping).collect(Collectors.toList());
            });
        }
        if (configuratorBuilder != null) {
            configuratorBuilder.accept(value, this);
        }
        super.init(width);
    }

}
