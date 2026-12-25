package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DefaultTransformableState$transformScope$1 implements TransformScope {
    public /* synthetic */ DefaultTransformableState this$0;

    /* renamed from: transformByWithCentroid-IEwrmTk, reason: not valid java name */
    public final void m258transformByWithCentroidIEwrmTk(long j, float f, long j2, float f2) {
        this.this$0.getOnTransformation().invoke(Offset.m2828boximpl(j), Float.valueOf(f), Offset.m2828boximpl(j2), Float.valueOf(f2));
    }
}
