package com.oplus.pantaconnect.sdk.extensions.networkmgr;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class Offset {
    private final long bootTimeOffset;
    private final long deviation;
    private final long rttTime;
    private final long wallTimeOffset;

    public Offset(long j, long j2, long j3, long j4) {
        this.wallTimeOffset = j;
        this.bootTimeOffset = j2;
        this.rttTime = j3;
        this.deviation = j4;
    }

    public static /* synthetic */ Offset copy$default(Offset offset, long j, long j2, long j3, long j4, int i, Object obj) {
        if ((i & 1) != 0) {
            j = offset.wallTimeOffset;
        }
        long j5 = j;
        if ((i & 2) != 0) {
            j2 = offset.bootTimeOffset;
        }
        long j6 = j2;
        if ((i & 4) != 0) {
            j3 = offset.rttTime;
        }
        return offset.copy(j5, j6, j3, (i & 8) != 0 ? offset.deviation : j4);
    }

    public final long component1() {
        return this.wallTimeOffset;
    }

    public final long component2() {
        return this.bootTimeOffset;
    }

    public final long component3() {
        return this.rttTime;
    }

    public final long component4() {
        return this.deviation;
    }

    public final Offset copy(long j, long j2, long j3, long j4) {
        return new Offset(j, j2, j3, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Offset)) {
            return false;
        }
        Offset offset = (Offset) obj;
        return this.wallTimeOffset == offset.wallTimeOffset && this.bootTimeOffset == offset.bootTimeOffset && this.rttTime == offset.rttTime && this.deviation == offset.deviation;
    }

    public final long getBootTimeOffset() {
        return this.bootTimeOffset;
    }

    public final long getDeviation() {
        return this.deviation;
    }

    public final long getRttTime() {
        return this.rttTime;
    }

    public final long getWallTimeOffset() {
        return this.wallTimeOffset;
    }

    public int hashCode() {
        return Long.hashCode(this.deviation) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.wallTimeOffset) * 31, 31, this.bootTimeOffset), 31, this.rttTime);
    }

    public String toString() {
        return "Offset(wallTimeOffset=" + this.wallTimeOffset + ", bootTimeOffset=" + this.bootTimeOffset + ", rttTime=" + this.rttTime + ", deviation=" + this.deviation + ')';
    }
}
