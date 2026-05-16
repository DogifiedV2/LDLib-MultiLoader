package com.lowdragmc.lowdraglib.gui.editor;

import com.lowdragmc.lowdraglib.gui.texture.ColorBorderTexture;
import com.lowdragmc.lowdraglib.gui.texture.ColorRectTexture;

/**
 * @author KilaBash
 * @date 2022/12/1
 * @implNote ColorPattern
 */
public enum ColorPattern {
    WHITE(0xffffffff),
    T_WHITE(0x88ffffff),
    BLACK(0xff222222),
    T_BLACK(0x44222222),
    PANEL_DARK(0xff15181b),
    PANEL(0xee202428),
    PANEL_HOVER(0xff3c4146),
    SEAL_BLACK(0xff313638),
    T_SEAL_BLACK(0xcc313638),
    DARK_GRAY(0xff444444),
    T_DARK_GRAY(0x88444444),
    GRAY(0xff666666),
    T_GRAY(0x66666666),
    LIGHT_GRAY(0xffa7a7a7),
    T_LIGHT_GRAY(0x88a7a7a7),
    GREEN(0xff33ff00),
    T_GREEN(0x8833ff00),
    RED(0xff9d0122),
    T_RED(0x889d0122),
    YELLOW(0xffffff33),
    T_YELLOW(0x88ffff33),
    CYAN(0xff337777),
    T_CYAN(0x88337777),
    ;
    public final int color;

    ColorPattern(int color) {
        this.color = color;
    }

    public ColorRectTexture rectTexture() {
        return new ColorRectTexture(color);
    }

    public ColorBorderTexture borderTexture(int border) {
        return new ColorBorderTexture(border, color);
    }

}
