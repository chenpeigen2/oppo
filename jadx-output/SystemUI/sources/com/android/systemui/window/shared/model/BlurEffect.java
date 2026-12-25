package com.android.systemui.window.shared.model;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BlurEffect {
    public final float radius;
    public final float scale;

    public BlurEffect(float f, float f2) {
        this.radius = f;
        this.scale = f2;
    }

    public final BlurEffect copy(float f, float f2) {
        return new BlurEffect(f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BlurEffect)) {
            return false;
        }
        BlurEffect blurEffect = (BlurEffect) obj;
        return Float.compare(this.radius, blurEffect.radius) == 0 && Float.compare(this.scale, blurEffect.scale) == 0;
    }

    public final float getRadius() {
        return this.radius;
    }

    public final float getScale() {
        return this.scale;
    }

    public final int hashCode() {
        return Float.hashCode(this.scale) + (Float.hashCode(this.radius) * 31);
    }

    public String toString() {
        return ListPopupWindow$$ExternalSyntheticOutline0.m("BlurEffect(radius=", this.radius, ", scale=", this.scale, ")");
    }
}
