package com.oplus.systemui.keyguard.clockstyle;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class WidgetColorEntity {
    public final int color;
    public final int darkColor;
    public final int lightColor;

    public WidgetColorEntity(int i, int i2, int i3) {
        this.color = i;
        this.lightColor = i2;
        this.darkColor = i3;
    }

    public final WidgetColorEntity copy(int i, int i2, int i3) {
        return new WidgetColorEntity(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WidgetColorEntity)) {
            return false;
        }
        WidgetColorEntity widgetColorEntity = (WidgetColorEntity) obj;
        return this.color == widgetColorEntity.color && this.lightColor == widgetColorEntity.lightColor && this.darkColor == widgetColorEntity.darkColor;
    }

    public final int getColor() {
        return this.color;
    }

    public final int getDarkColor() {
        return this.darkColor;
    }

    public final int getLightColor() {
        return this.lightColor;
    }

    public final int hashCode() {
        return Integer.hashCode(this.darkColor) + MonoSpline$$ExternalSyntheticOutline0.m(this.lightColor, Integer.hashCode(this.color) * 31, 31);
    }

    public String toString() {
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.darkColor, ")", FloatList$$ExternalSyntheticOutline0.m("WidgetColorEntity(color=", this.color, this.lightColor, ", lightColor=", ", darkColor="));
    }
}
