package com.android.systemui.keyguard.ui.viewmodel;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BurnInOffsets {
    public final float progress;
    public final int x;
    public final int y;

    public BurnInOffsets(int i, int i2, float f) {
        this.x = i;
        this.y = i2;
        this.progress = f;
    }

    public final BurnInOffsets copy(int i, int i2, float f) {
        return new BurnInOffsets(i, i2, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BurnInOffsets)) {
            return false;
        }
        BurnInOffsets burnInOffsets = (BurnInOffsets) obj;
        return this.x == burnInOffsets.x && this.y == burnInOffsets.y && Float.compare(this.progress, burnInOffsets.progress) == 0;
    }

    public final float getProgress() {
        return this.progress;
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    public final int hashCode() {
        return Float.hashCode(this.progress) + MonoSpline$$ExternalSyntheticOutline0.m(this.y, Integer.hashCode(this.x) * 31, 31);
    }

    public String toString() {
        return DpCornerSize$$ExternalSyntheticOutline0.m(this.progress, ")", FloatList$$ExternalSyntheticOutline0.m("BurnInOffsets(x=", this.x, this.y, ", y=", ", progress="));
    }
}
