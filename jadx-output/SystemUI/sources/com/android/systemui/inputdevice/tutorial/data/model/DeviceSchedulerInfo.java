package com.android.systemui.inputdevice.tutorial.data.model;

import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceSchedulerInfo {
    private Instant firstConnectionTime;
    private Instant launchedTime;
    private Instant notifiedTime;

    public DeviceSchedulerInfo(Long l, Long l2, Long l3) {
        this(l != null ? Instant.ofEpochSecond(l.longValue()) : null, l2 != null ? Instant.ofEpochSecond(l2.longValue()) : null, l3 != null ? Instant.ofEpochSecond(l3.longValue()) : null);
    }

    public final Instant component1() {
        return this.launchedTime;
    }

    public final Instant component2() {
        return this.firstConnectionTime;
    }

    public final Instant component3() {
        return this.notifiedTime;
    }

    public final DeviceSchedulerInfo copy(Instant instant, Instant instant2, Instant instant3) {
        return new DeviceSchedulerInfo(instant, instant2, instant3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceSchedulerInfo)) {
            return false;
        }
        DeviceSchedulerInfo deviceSchedulerInfo = (DeviceSchedulerInfo) obj;
        return Intrinsics.areEqual(this.launchedTime, deviceSchedulerInfo.launchedTime) && Intrinsics.areEqual(this.firstConnectionTime, deviceSchedulerInfo.firstConnectionTime) && Intrinsics.areEqual(this.notifiedTime, deviceSchedulerInfo.notifiedTime);
    }

    public final Instant getFirstConnectionTime() {
        return this.firstConnectionTime;
    }

    public final Instant getLaunchedTime() {
        return this.launchedTime;
    }

    public final Instant getNotifiedTime() {
        return this.notifiedTime;
    }

    public final boolean getWasEverConnected() {
        return this.firstConnectionTime != null;
    }

    public final int hashCode() {
        Instant instant = this.launchedTime;
        int iHashCode = (instant == null ? 0 : instant.hashCode()) * 31;
        Instant instant2 = this.firstConnectionTime;
        int iHashCode2 = (iHashCode + (instant2 == null ? 0 : instant2.hashCode())) * 31;
        Instant instant3 = this.notifiedTime;
        return iHashCode2 + (instant3 != null ? instant3.hashCode() : 0);
    }

    public final boolean isLaunched() {
        return this.launchedTime != null;
    }

    public final boolean isNotified() {
        return this.notifiedTime != null;
    }

    public final void setFirstConnectionTime(Instant instant) {
        this.firstConnectionTime = instant;
    }

    public final void setLaunchedTime(Instant instant) {
        this.launchedTime = instant;
    }

    public final void setNotifiedTime(Instant instant) {
        this.notifiedTime = instant;
    }

    public String toString() {
        return "DeviceSchedulerInfo(launchedTime=" + this.launchedTime + ", firstConnectionTime=" + this.firstConnectionTime + ", notifiedTime=" + this.notifiedTime + ")";
    }

    public DeviceSchedulerInfo(Instant instant, Instant instant2, Instant instant3) {
        this.launchedTime = instant;
        this.firstConnectionTime = instant2;
        this.notifiedTime = instant3;
    }
}
