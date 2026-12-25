package androidx.compose.ui.input.pointer.util;

import androidx.compose.ui.input.pointer.PointerInputChange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface PlatformVelocityTracker {
    /* renamed from: addPointerInputChange-Uv8p0NA */
    void mo3803addPointerInputChangeUv8p0NA(PointerInputChange pointerInputChange, long j);

    /* renamed from: addPosition-Uv8p0NA */
    void mo3804addPositionUv8p0NA(long j, long j2);

    /* renamed from: calculateVelocity-AH228Gc */
    long mo3805calculateVelocityAH228Gc(long j);

    void resetTracking();
}
