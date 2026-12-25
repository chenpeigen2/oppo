package com.oplus.deviceplugin.sdk.entity;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SmoothRoundCorner {
    public float radius;
    public float weight;

    public SmoothRoundCorner(float f, float f2) {
        this.radius = f;
        this.weight = f2;
    }

    public final SmoothRoundCorner copy(float f, float f2) {
        return new SmoothRoundCorner(f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SmoothRoundCorner)) {
            return false;
        }
        SmoothRoundCorner smoothRoundCorner = (SmoothRoundCorner) obj;
        return Float.compare(this.radius, smoothRoundCorner.radius) == 0 && Float.compare(this.weight, smoothRoundCorner.weight) == 0;
    }

    public final float getRadius() {
        return this.radius;
    }

    public final float getWeight() {
        return this.weight;
    }

    public final int hashCode() {
        return Float.hashCode(this.weight) + (Float.hashCode(this.radius) * 31);
    }

    public final void setRadius(float f) {
        this.radius = f;
    }

    public final void setWeight(float f) {
        this.weight = f;
    }

    public String toString() {
        return ListPopupWindow$$ExternalSyntheticOutline0.m("SmoothRoundCorner(radius=", this.radius, ", weight=", this.weight, ")");
    }
}
