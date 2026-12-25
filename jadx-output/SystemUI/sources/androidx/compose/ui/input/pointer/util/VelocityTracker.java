package androidx.compose.ui.input.pointer.util;

import androidx.compose.ui.unit.VelocityKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class VelocityTracker {
    private final PlatformVelocityTracker platformVelocityTracker = PlatformVelocityTracker_androidKt.PlatformVelocityTracker();

    /* renamed from: addPosition-Uv8p0NA, reason: not valid java name */
    public final void m3809addPositionUv8p0NA(long j, long j2) {
        this.platformVelocityTracker.mo3804addPositionUv8p0NA(j, j2);
    }

    /* renamed from: calculateVelocity-9UxMQ8M, reason: not valid java name */
    public final long m3810calculateVelocity9UxMQ8M() {
        return this.platformVelocityTracker.mo3805calculateVelocityAH228Gc(VelocityKt.Velocity(Float.MAX_VALUE, Float.MAX_VALUE));
    }

    /* renamed from: calculateVelocity-AH228Gc, reason: not valid java name */
    public final long m3811calculateVelocityAH228Gc(long j) {
        return this.platformVelocityTracker.mo3805calculateVelocityAH228Gc(j);
    }

    public final PlatformVelocityTracker getPlatformVelocityTracker$ui() {
        return this.platformVelocityTracker;
    }

    public final void resetTracking() {
        this.platformVelocityTracker.resetTracking();
    }
}
