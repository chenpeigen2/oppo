package com.android.systemui.haptics.slider;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SeekableSliderTrackerConfig {
    public final float jumpThreshold;
    public final float lowerBookendThreshold;
    public final float upperBookendThreshold;
    public final long waitTimeMillis;

    public /* synthetic */ SeekableSliderTrackerConfig(float f, float f2, int i) {
        this(0.02f, (i & 4) != 0 ? 0.05f : f, (i & 8) != 0 ? 0.95f : f2, 100L);
    }

    public final SeekableSliderTrackerConfig copy(long j, float f, float f2, float f3) {
        return new SeekableSliderTrackerConfig(f, f2, f3, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SeekableSliderTrackerConfig)) {
            return false;
        }
        SeekableSliderTrackerConfig seekableSliderTrackerConfig = (SeekableSliderTrackerConfig) obj;
        return this.waitTimeMillis == seekableSliderTrackerConfig.waitTimeMillis && Float.compare(this.jumpThreshold, seekableSliderTrackerConfig.jumpThreshold) == 0 && Float.compare(this.lowerBookendThreshold, seekableSliderTrackerConfig.lowerBookendThreshold) == 0 && Float.compare(this.upperBookendThreshold, seekableSliderTrackerConfig.upperBookendThreshold) == 0;
    }

    public final float getJumpThreshold() {
        return this.jumpThreshold;
    }

    public final float getLowerBookendThreshold() {
        return this.lowerBookendThreshold;
    }

    public final float getUpperBookendThreshold() {
        return this.upperBookendThreshold;
    }

    public final long getWaitTimeMillis() {
        return this.waitTimeMillis;
    }

    public final int hashCode() {
        return Float.hashCode(this.upperBookendThreshold) + ChangeSize$$ExternalSyntheticOutline0.m(this.lowerBookendThreshold, ChangeSize$$ExternalSyntheticOutline0.m(this.jumpThreshold, Long.hashCode(this.waitTimeMillis) * 31, 31), 31);
    }

    public String toString() {
        return "SeekableSliderTrackerConfig(waitTimeMillis=" + this.waitTimeMillis + ", jumpThreshold=" + this.jumpThreshold + ", lowerBookendThreshold=" + this.lowerBookendThreshold + ", upperBookendThreshold=" + this.upperBookendThreshold + ")";
    }

    public SeekableSliderTrackerConfig(float f, float f2, float f3, long j) {
        this.waitTimeMillis = j;
        this.jumpThreshold = f;
        this.lowerBookendThreshold = f2;
        this.upperBookendThreshold = f3;
    }
}
