package com.android.systemui.statusbar.notification;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TopBottomRoundness {
    public final float bottomRoundness;
    public final float topRoundness;

    public /* synthetic */ TopBottomRoundness(float f, float f2, int i) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2);
    }

    public final TopBottomRoundness copy(float f, float f2) {
        return new TopBottomRoundness(f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TopBottomRoundness)) {
            return false;
        }
        TopBottomRoundness topBottomRoundness = (TopBottomRoundness) obj;
        return Float.compare(this.topRoundness, topBottomRoundness.topRoundness) == 0 && Float.compare(this.bottomRoundness, topBottomRoundness.bottomRoundness) == 0;
    }

    public final float getBottomRoundness() {
        return this.bottomRoundness;
    }

    public final float getTopRoundness() {
        return this.topRoundness;
    }

    public final int hashCode() {
        return Float.hashCode(this.bottomRoundness) + (Float.hashCode(this.topRoundness) * 31);
    }

    public String toString() {
        return ListPopupWindow$$ExternalSyntheticOutline0.m("TopBottomRoundness(topRoundness=", this.topRoundness, ", bottomRoundness=", this.bottomRoundness, ")");
    }

    public TopBottomRoundness(float f, float f2) {
        this.topRoundness = f;
        this.bottomRoundness = f2;
    }
}
