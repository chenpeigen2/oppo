package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface TransformScope {
    /* renamed from: transformByWithCentroid-IEwrmTk$default, reason: not valid java name */
    static /* synthetic */ void m337transformByWithCentroidIEwrmTk$default(TransformScope transformScope, long j, float f, long j2, float f2, int i) {
        if ((i & 2) != 0) {
            f = 1.0f;
        }
        float f3 = f;
        if ((i & 4) != 0) {
            j2 = Offset.Companion.m2843getZeroF1C5BW0();
        }
        long j3 = j2;
        if ((i & 8) != 0) {
            f2 = 0.0f;
        }
        ((DefaultTransformableState$transformScope$1) transformScope).m258transformByWithCentroidIEwrmTk(j, f3, j3, f2);
    }
}
