package com.android.mechanics;

import java.util.Set;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MotionValueCollection$keepRunning$2$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ Set f$0;
    public /* synthetic */ MotionValueCollection f$1;

    /* JADX WARN: Removed duplicated region for block: B:25:0x007c  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke() {
        /*
            r2 = this;
            java.util.Set r0 = r2.f$0
            com.android.mechanics.MotionValueCollection r2 = r2.f$1
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L17
            androidx.compose.runtime.snapshots.SnapshotStateSet r1 = com.android.mechanics.MotionValueCollection.access$getManagedComputations$p(r2)
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L7c
        L17:
            androidx.compose.runtime.snapshots.SnapshotStateSet r1 = com.android.mechanics.MotionValueCollection.access$getManagedComputations$p(r2)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto L7e
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L31
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L31
            goto L48
        L31:
            java.util.Iterator r0 = r0.iterator()
        L35:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L48
            java.lang.Object r1 = r0.next()
            com.android.mechanics.ManagedMotionComputation r1 = (com.android.mechanics.ManagedMotionComputation) r1
            boolean r1 = r1.wantWakeup()
            if (r1 == 0) goto L35
            goto L7e
        L48:
            kotlin.jvm.functions.Function0 r0 = r2.getInput$frameworks__libs__systemui__mechanics__android_common__mechanics()
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r1 = r2.getCurrentInput()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L7e
            com.android.mechanics.GestureContext r0 = r2.getGestureContext$frameworks__libs__systemui__mechanics__android_common__mechanics()
            com.android.mechanics.spec.InputDirection r0 = r0.getDirection()
            com.android.mechanics.spec.InputDirection r1 = r2.getCurrentDirection()
            if (r0 != r1) goto L7e
            com.android.mechanics.GestureContext r0 = r2.getGestureContext$frameworks__libs__systemui__mechanics__android_common__mechanics()
            float r0 = r0.getDragOffset()
            float r2 = r2.getCurrentGestureDragOffset()
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L7e
        L7c:
            r2 = 0
            goto L7f
        L7e:
            r2 = 1
        L7f:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.mechanics.MotionValueCollection$keepRunning$2$$ExternalSyntheticLambda1.invoke():java.lang.Object");
    }
}
