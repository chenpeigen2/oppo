package com.android.launcher3.icons.mono;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ColorList {
    public final int badgeBackgroundColor;
    public final int badgeForegroundColor;
    public final int iconAdaptiveBackgroundColor;
    public final int iconBackgroundColor;
    public final int iconForegroundColor;

    public ColorList(int i, int i2, int i3, int i4, int i5) {
        this.iconBackgroundColor = i;
        this.iconForegroundColor = i2;
        this.iconAdaptiveBackgroundColor = i3;
        this.badgeBackgroundColor = i4;
        this.badgeForegroundColor = i5;
    }

    public final ColorList copy(int i, int i2, int i3, int i4, int i5) {
        return new ColorList(i, i2, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ColorList)) {
            return false;
        }
        ColorList colorList = (ColorList) obj;
        return this.iconBackgroundColor == colorList.iconBackgroundColor && this.iconForegroundColor == colorList.iconForegroundColor && this.iconAdaptiveBackgroundColor == colorList.iconAdaptiveBackgroundColor && this.badgeBackgroundColor == colorList.badgeBackgroundColor && this.badgeForegroundColor == colorList.badgeForegroundColor;
    }

    public final int getBadgeBackgroundColor() {
        return this.badgeBackgroundColor;
    }

    public final int getBadgeForegroundColor() {
        return this.badgeForegroundColor;
    }

    public final int getIconAdaptiveBackgroundColor() {
        return this.iconAdaptiveBackgroundColor;
    }

    public final int getIconBackgroundColor() {
        return this.iconBackgroundColor;
    }

    public final int getIconForegroundColor() {
        return this.iconForegroundColor;
    }

    public final int hashCode() {
        return Integer.hashCode(this.badgeForegroundColor) + MonoSpline$$ExternalSyntheticOutline0.m(this.badgeBackgroundColor, MonoSpline$$ExternalSyntheticOutline0.m(this.iconAdaptiveBackgroundColor, MonoSpline$$ExternalSyntheticOutline0.m(this.iconForegroundColor, Integer.hashCode(this.iconBackgroundColor) * 31, 31), 31), 31);
    }

    public String toString() {
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("ColorList(iconBackgroundColor=", this.iconBackgroundColor, this.iconForegroundColor, ", iconForegroundColor=", ", iconAdaptiveBackgroundColor=");
        RectList$$ExternalSyntheticOutline0.m(this.iconAdaptiveBackgroundColor, this.badgeBackgroundColor, ", badgeBackgroundColor=", ", badgeForegroundColor=", sbM);
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.badgeForegroundColor, ")", sbM);
    }
}
