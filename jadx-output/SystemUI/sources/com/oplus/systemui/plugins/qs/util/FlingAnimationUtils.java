package com.oplus.systemui.plugins.qs.util;

import android.util.DisplayMetrics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class FlingAnimationUtils {
    public float mHighVelocityPxPerSecond;
    public float mMinVelocityPxPerSecond;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Builder {
        public final DisplayMetrics mDisplayMetrics;

        public Builder(DisplayMetrics displayMetrics) {
            this.mDisplayMetrics = displayMetrics;
        }

        public Builder setMaxLengthSeconds(float f) {
            return this;
        }

        public Builder setSpeedUpFactor(float f) {
            return this;
        }

        public Builder setX2(float f) {
            return this;
        }

        public Builder setY2(float f) {
            return this;
        }
    }

    public float getHighVelocityPxPerSecond() {
        return this.mHighVelocityPxPerSecond;
    }

    public float getMinVelocityPxPerSecond() {
        return this.mMinVelocityPxPerSecond;
    }
}
