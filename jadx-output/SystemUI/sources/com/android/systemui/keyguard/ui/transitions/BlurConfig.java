package com.android.systemui.keyguard.ui.transitions;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BlurConfig {
    public final float maxBlurRadiusPx;
    public final float minBlurRadiusPx;

    public BlurConfig(float f, float f2) {
        this.minBlurRadiusPx = f;
        this.maxBlurRadiusPx = f2;
    }

    public final BlurConfig copy(float f, float f2) {
        return new BlurConfig(f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BlurConfig)) {
            return false;
        }
        BlurConfig blurConfig = (BlurConfig) obj;
        return Float.compare(this.minBlurRadiusPx, blurConfig.minBlurRadiusPx) == 0 && Float.compare(this.maxBlurRadiusPx, blurConfig.maxBlurRadiusPx) == 0;
    }

    public final float getMaxBlurRadiusPx() {
        return this.maxBlurRadiusPx;
    }

    public final float getMinBlurRadiusPx() {
        return this.minBlurRadiusPx;
    }

    public final int hashCode() {
        return Float.hashCode(this.maxBlurRadiusPx) + (Float.hashCode(this.minBlurRadiusPx) * 31);
    }

    public String toString() {
        return ListPopupWindow$$ExternalSyntheticOutline0.m("BlurConfig(minBlurRadiusPx=", this.minBlurRadiusPx, ", maxBlurRadiusPx=", this.maxBlurRadiusPx, ")");
    }

    public BlurConfig() {
        this(0.0f, 0.0f);
    }
}
