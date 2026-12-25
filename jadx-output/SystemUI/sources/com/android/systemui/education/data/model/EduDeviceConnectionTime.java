package com.android.systemui.education.data.model;

import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class EduDeviceConnectionTime {
    private final Instant keyboardFirstConnectionTime;
    private final Instant touchpadFirstConnectionTime;

    public EduDeviceConnectionTime(Instant instant, Instant instant2) {
        this.keyboardFirstConnectionTime = instant;
        this.touchpadFirstConnectionTime = instant2;
    }

    public static /* synthetic */ EduDeviceConnectionTime copy$default(EduDeviceConnectionTime eduDeviceConnectionTime, Instant instant, Instant instant2, int i) {
        if ((i & 1) != 0) {
            instant = eduDeviceConnectionTime.keyboardFirstConnectionTime;
        }
        if ((i & 2) != 0) {
            instant2 = eduDeviceConnectionTime.touchpadFirstConnectionTime;
        }
        return eduDeviceConnectionTime.copy(instant, instant2);
    }

    public final Instant component1() {
        return this.keyboardFirstConnectionTime;
    }

    public final Instant component2() {
        return this.touchpadFirstConnectionTime;
    }

    public final EduDeviceConnectionTime copy(Instant instant, Instant instant2) {
        return new EduDeviceConnectionTime(instant, instant2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EduDeviceConnectionTime)) {
            return false;
        }
        EduDeviceConnectionTime eduDeviceConnectionTime = (EduDeviceConnectionTime) obj;
        return Intrinsics.areEqual(this.keyboardFirstConnectionTime, eduDeviceConnectionTime.keyboardFirstConnectionTime) && Intrinsics.areEqual(this.touchpadFirstConnectionTime, eduDeviceConnectionTime.touchpadFirstConnectionTime);
    }

    public final Instant getKeyboardFirstConnectionTime() {
        return this.keyboardFirstConnectionTime;
    }

    public final Instant getTouchpadFirstConnectionTime() {
        return this.touchpadFirstConnectionTime;
    }

    public final int hashCode() {
        Instant instant = this.keyboardFirstConnectionTime;
        int iHashCode = (instant == null ? 0 : instant.hashCode()) * 31;
        Instant instant2 = this.touchpadFirstConnectionTime;
        return iHashCode + (instant2 != null ? instant2.hashCode() : 0);
    }

    public String toString() {
        return "EduDeviceConnectionTime(keyboardFirstConnectionTime=" + this.keyboardFirstConnectionTime + ", touchpadFirstConnectionTime=" + this.touchpadFirstConnectionTime + ")";
    }
}
