package com.android.systemui.util.sensors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ThresholdSensorEvent {
    public boolean mBelow;
    public long mTimestampNs;

    public boolean getBelow() {
        return this.mBelow;
    }

    public long getTimestampMs() {
        return this.mTimestampNs / 1000000;
    }

    public long getTimestampNs() {
        return this.mTimestampNs;
    }

    public final String toString() {
        return "{near=" + this.mBelow + ", timestamp_ns=" + this.mTimestampNs + "}";
    }
}
