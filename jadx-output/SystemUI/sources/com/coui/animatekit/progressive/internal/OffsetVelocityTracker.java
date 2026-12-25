package com.coui.animatekit.progressive.internal;

import android.os.SystemClock;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OffsetVelocityTracker {
    private static final Companion Companion = new Companion();
    public boolean hasLast;
    public int lastOffset;
    public long lastTimeMs;
    public float velocityPxPerSecond;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public final void addMovement(int i) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (!this.hasLast) {
            this.lastOffset = i;
            this.lastTimeMs = SystemClock.uptimeMillis();
            this.velocityPxPerSecond = 0.0f;
            this.hasLast = true;
            return;
        }
        long j = jUptimeMillis - this.lastTimeMs;
        if (j > 0) {
            this.velocityPxPerSecond = ((i - this.lastOffset) * 1000.0f) / j;
        }
        this.lastOffset = i;
        this.lastTimeMs = jUptimeMillis;
    }
}
