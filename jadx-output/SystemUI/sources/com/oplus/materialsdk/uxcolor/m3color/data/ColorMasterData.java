package com.oplus.materialsdk.uxcolor.m3color.data;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ColorMasterData {
    public final int accent;
    public final int background;
    public final int container;
    public final int hue;
    public final int hueSecondary;
    public final int iconColorAccent;
    public final int iconColorBackground;
    public final int iconColorPrimary;
    public final int iconColorSecondary;
    public final int primary;
    public final int quaternary;
    public final int secondary;
    public final int secondaryVariant;
    public final int tertiary;
    public final int theme;

    public ColorMasterData(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        this.accent = i;
        this.theme = i2;
        this.primary = i3;
        this.secondary = i4;
        this.secondaryVariant = i5;
        this.tertiary = i6;
        this.quaternary = i7;
        this.container = i8;
        this.hue = i9;
        this.hueSecondary = i10;
        this.background = i11;
        this.iconColorAccent = i12;
        this.iconColorPrimary = i13;
        this.iconColorSecondary = i14;
        this.iconColorBackground = i15;
    }

    public final ColorMasterData copy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        return new ColorMasterData(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ColorMasterData)) {
            return false;
        }
        ColorMasterData colorMasterData = (ColorMasterData) obj;
        return this.accent == colorMasterData.accent && this.theme == colorMasterData.theme && this.primary == colorMasterData.primary && this.secondary == colorMasterData.secondary && this.secondaryVariant == colorMasterData.secondaryVariant && this.tertiary == colorMasterData.tertiary && this.quaternary == colorMasterData.quaternary && this.container == colorMasterData.container && this.hue == colorMasterData.hue && this.hueSecondary == colorMasterData.hueSecondary && this.background == colorMasterData.background && this.iconColorAccent == colorMasterData.iconColorAccent && this.iconColorPrimary == colorMasterData.iconColorPrimary && this.iconColorSecondary == colorMasterData.iconColorSecondary && this.iconColorBackground == colorMasterData.iconColorBackground;
    }

    public final int getAccent() {
        return this.accent;
    }

    public final int getBackground() {
        return this.background;
    }

    public final int getContainer() {
        return this.container;
    }

    public final int getHue() {
        return this.hue;
    }

    public final int getHueSecondary() {
        return this.hueSecondary;
    }

    public final int getIconColorAccent() {
        return this.iconColorAccent;
    }

    public final int getIconColorBackground() {
        return this.iconColorBackground;
    }

    public final int getIconColorPrimary() {
        return this.iconColorPrimary;
    }

    public final int getIconColorSecondary() {
        return this.iconColorSecondary;
    }

    public final int getPrimary() {
        return this.primary;
    }

    public final int getQuaternary() {
        return this.quaternary;
    }

    public final int getSecondary() {
        return this.secondary;
    }

    public final int getSecondaryVariant() {
        return this.secondaryVariant;
    }

    public final int getTertiary() {
        return this.tertiary;
    }

    public final int getTheme() {
        return this.theme;
    }

    public final int hashCode() {
        return (((((((((((((((((((((((((((this.accent * 31) + this.theme) * 31) + this.primary) * 31) + this.secondary) * 31) + this.secondaryVariant) * 31) + this.tertiary) * 31) + this.quaternary) * 31) + this.container) * 31) + this.hue) * 31) + this.hueSecondary) * 31) + this.background) * 31) + this.iconColorAccent) * 31) + this.iconColorPrimary) * 31) + this.iconColorSecondary) * 31) + this.iconColorBackground;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ColorMasterData(accent=");
        sb.append(this.accent);
        sb.append(", theme=");
        sb.append(this.theme);
        sb.append(", primary=");
        sb.append(this.primary);
        sb.append(", secondary=");
        sb.append(this.secondary);
        sb.append(", secondaryVariant=");
        sb.append(this.secondaryVariant);
        sb.append(", tertiary=");
        sb.append(this.tertiary);
        sb.append(", quaternary=");
        sb.append(this.quaternary);
        sb.append(", container=");
        sb.append(this.container);
        sb.append(", hue=");
        sb.append(this.hue);
        sb.append(", hueSecondary=");
        sb.append(this.hueSecondary);
        sb.append(", background=");
        sb.append(this.background);
        sb.append(", iconColorAccent=");
        sb.append(this.iconColorAccent);
        sb.append(", iconColorPrimary=");
        sb.append(this.iconColorPrimary);
        sb.append(", iconColorSecondary=");
        sb.append(this.iconColorSecondary);
        sb.append(", iconColorBackground=");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.iconColorBackground, ")", sb);
    }
}
