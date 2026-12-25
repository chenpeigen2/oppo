package com.android.systemui.power;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BatteryStateSnapshot {
    public abstract long getAverageTimeToDischargeMillis();

    public abstract int getBatteryLevel();

    public abstract int getBatteryStatus();

    public abstract int getBucket();

    public abstract int getLowLevelThreshold();

    public abstract boolean getPlugged();

    public abstract int getSevereLevelThreshold();

    public abstract long getTimeRemainingMillis();

    public abstract String toString();
}
