package com.lowdragmc.lowdraglib.gui.editor.configurator;

import com.lowdragmc.lowdraglib.gui.editor.ColorPattern;
import com.lowdragmc.lowdraglib.gui.editor.Icons;
import com.lowdragmc.lowdraglib.gui.texture.ColorBorderTexture;
import com.lowdragmc.lowdraglib.gui.texture.ColorRectTexture;
import com.lowdragmc.lowdraglib.gui.texture.GuiTextureGroup;
import com.lowdragmc.lowdraglib.gui.widget.SwitchWidget;
import com.lowdragmc.lowdraglib.utils.Position;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

import javax.annotation.Nonnull;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * @author KilaBash
 * @date 2022/12/3
 * @implNote BooleanConfigurator
 */
public class BooleanConfigurator extends ValueConfigurator<Boolean>{
    protected SwitchWidget switchWidget;

    public BooleanConfigurator(String name, Supplier<Boolean> supplier, Consumer<Boolean> onUpdate, @Nonnull Boolean defaultValue, boolean forceUpdate) {
        super(name, supplier, onUpdate, defaultValue, forceUpdate);
        if (value == null) value = defaultValue;
    }

    @Override
    protected void onValueUpdate(Boolean newValue) {
        if (newValue == null) newValue = defaultValue;
        if (newValue.equals(value)) return;
        super.onValueUpdate(newValue);
        switchWidget.setPressed(newValue);
    }

    protected void setValueFromUi(boolean pressed) {
        value = pressed;
        switchWidget.setPressed(pressed);
        updateValue();
    }

    @Override
    public void init(int width) {
        super.init(width);
        int toggleX = Math.max(3, width - rightWidth - 16);
        addWidget(switchWidget = new SwitchWidget(toggleX, 1, 12, 12, (cd, pressed) -> setValueFromUi(pressed)));
        switchWidget.setPressed(value);
        switchWidget.setTexture(
                new GuiTextureGroup(new ColorRectTexture(0xff3c4146).setRadius(2), new ColorBorderTexture(-1, ColorPattern.WHITE.color).setRadius(2)),
                new GuiTextureGroup(new ColorRectTexture(0xff3c4146).setRadius(2), new ColorBorderTexture(-1, ColorPattern.GREEN.color).setRadius(2),
                        Icons.CHECK.copy().setColor(ColorPattern.GREEN.color)))
                .setHoverTexture(new GuiTextureGroup(new ColorRectTexture(0xff666666).setRadius(2), new ColorBorderTexture(-1, ColorPattern.WHITE.color).setRadius(2)));
    }

    @Override
    @Environment(EnvType.CLIENT)
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (super.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }
        if (button == 0 && isMouseOverElement(mouseX, mouseY)) {
            Position position = getPosition();
            if (mouseX < position.x + width - rightWidth) {
                setValueFromUi(!Boolean.TRUE.equals(value));
                playButtonClickSound();
                return true;
            }
        }
        return false;
    }
}
