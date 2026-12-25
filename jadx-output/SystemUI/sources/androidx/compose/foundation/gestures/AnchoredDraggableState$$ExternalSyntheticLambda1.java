package androidx.compose.foundation.gestures;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AnchoredDraggableState$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AnchoredDraggableState f$0;

    public /* synthetic */ AnchoredDraggableState$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke() {
        /*
            r4 = this;
            int r0 = r4.$r8$classId
            androidx.compose.foundation.gestures.AnchoredDraggableState r4 = r4.f$0
            switch(r0) {
                case 0: goto L61;
                case 1: goto L19;
                case 2: goto L14;
                default: goto L7;
            }
        L7:
            androidx.compose.foundation.gestures.DraggableAnchors r0 = r4.getAnchors()
            java.lang.Object r4 = r4.getTargetValue()
            kotlin.Pair r4 = kotlin.TuplesKt.to(r0, r4)
            return r4
        L14:
            androidx.compose.foundation.gestures.DraggableAnchors r4 = r4.getAnchors()
            return r4
        L19:
            androidx.compose.foundation.gestures.DraggableAnchors r0 = r4.getAnchors()
            java.lang.Object r1 = r4.getSettledValue()
            androidx.compose.foundation.gestures.DefaultDraggableAnchors r0 = (androidx.compose.foundation.gestures.DefaultDraggableAnchors) r0
            float r0 = r0.positionOf(r1)
            androidx.compose.foundation.gestures.DraggableAnchors r1 = r4.getAnchors()
            java.lang.Object r2 = r4.getTargetValue()
            androidx.compose.foundation.gestures.DefaultDraggableAnchors r1 = (androidx.compose.foundation.gestures.DefaultDraggableAnchors) r1
            float r1 = r1.positionOf(r2)
            float r1 = r1 - r0
            float r2 = java.lang.Math.abs(r1)
            boolean r3 = java.lang.Float.isNaN(r2)
            if (r3 != 0) goto L5a
            r3 = 897988541(0x358637bd, float:1.0E-6)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L5a
            float r4 = r4.requireOffset()
            float r4 = r4 - r0
            float r4 = r4 / r1
            int r0 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r0 >= 0) goto L53
            r4 = 0
            goto L5c
        L53:
            r0 = 1065353199(0x3f7fffef, float:0.999999)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 <= 0) goto L5c
        L5a:
            r4 = 1065353216(0x3f800000, float:1.0)
        L5c:
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            return r4
        L61:
            java.lang.Object r4 = androidx.compose.foundation.gestures.AnchoredDraggableState.m248$r8$lambda$jF1vLY3eib_omE0BWBCRZQxlp0(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AnchoredDraggableState$$ExternalSyntheticLambda1.invoke():java.lang.Object");
    }
}
