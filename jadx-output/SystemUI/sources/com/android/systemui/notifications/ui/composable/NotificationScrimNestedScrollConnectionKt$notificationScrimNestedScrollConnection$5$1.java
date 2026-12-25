package com.android.systemui.notifications.ui.composable;

import androidx.compose.foundation.gestures.FlingBehavior;
import com.android.compose.nestedscroll.ScrollController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationScrimNestedScrollConnectionKt$notificationScrimNestedScrollConnection$5$1 implements ScrollController {
    public /* synthetic */ Function1 $animateScrimOffset;
    public /* synthetic */ FlingBehavior $flingBehavior;
    public /* synthetic */ float $maxScrimOffset;
    public /* synthetic */ Function0 $minScrimOffset;
    public /* synthetic */ Function1 $onStop;
    public /* synthetic */ Function0 $scrimOffset;
    public /* synthetic */ Function1 $snapScrimOffset;

    @Override // com.android.compose.nestedscroll.ScrollController
    public final void onCancel() {
        this.$onStop.invoke(Float.valueOf(0.0f));
        float fFloatValue = ((Number) this.$scrimOffset.invoke()).floatValue();
        Function0 function0 = this.$minScrimOffset;
        if (fFloatValue < ((Number) function0.invoke()).floatValue()) {
            this.$animateScrimOffset.invoke(function0.invoke());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0018 A[PHI: r1
  0x0018: PHI (r1v7 float) = (r1v6 float), (r1v9 float) binds: [B:8:0x0029, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.android.compose.nestedscroll.ScrollController
    /* renamed from: onScroll-CXx0G_w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float mo4977onScrollCXx0G_w(float r4) {
        /*
            r3 = this;
            kotlin.jvm.functions.Function0 r0 = r3.$scrimOffset
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r1 = 0
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 <= 0) goto L1a
            float r1 = r3.$maxScrimOffset
            float r1 = r1 - r0
            int r2 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r2 <= 0) goto L2c
        L18:
            r4 = r1
            goto L2c
        L1a:
            kotlin.jvm.functions.Function0 r1 = r3.$minScrimOffset
            java.lang.Object r1 = r1.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            float r1 = r1 - r0
            int r2 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r2 >= 0) goto L2c
            goto L18
        L2c:
            kotlin.jvm.functions.Function1 r3 = r3.$snapScrimOffset
            float r0 = r0 + r4
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r3.invoke(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.NotificationScrimNestedScrollConnectionKt$notificationScrimNestedScrollConnection$5$1.mo4977onScrollCXx0G_w(float):float");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // com.android.compose.nestedscroll.ScrollController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onStop(com.android.compose.nestedscroll.OnStopScope r6, float r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            kotlin.jvm.functions.Function0 r0 = r5.$minScrimOffset
            boolean r1 = r8 instanceof com.android.systemui.notifications.ui.composable.NotificationScrimNestedScrollConnectionKt$notificationScrimNestedScrollConnection$5$1$onStop$1
            if (r1 == 0) goto L15
            r1 = r8
            com.android.systemui.notifications.ui.composable.NotificationScrimNestedScrollConnectionKt$notificationScrimNestedScrollConnection$5$1$onStop$1 r1 = (com.android.systemui.notifications.ui.composable.NotificationScrimNestedScrollConnectionKt$notificationScrimNestedScrollConnection$5$1$onStop$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.notifications.ui.composable.NotificationScrimNestedScrollConnectionKt$notificationScrimNestedScrollConnection$5$1$onStop$1 r1 = new com.android.systemui.notifications.ui.composable.NotificationScrimNestedScrollConnectionKt$notificationScrimNestedScrollConnection$5$1$onStop$1
            r1.<init>(r5, r8)
        L1a:
            java.lang.Object r8 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L38
            if (r3 != r4) goto L31
            float r7 = r1.F$0
            java.lang.Object r6 = r1.L$0
            com.android.compose.nestedscroll.OnStopScope r6 = (com.android.compose.nestedscroll.OnStopScope) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4e
        L31:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L38:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.foundation.gestures.FlingBehavior r8 = r5.$flingBehavior
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r1.L$0 = r3
            r1.F$0 = r7
            r1.label = r4
            java.lang.Object r8 = r6.flingToScroll(r7, r8, r1)
            if (r8 != r2) goto L4e
            return r2
        L4e:
            java.lang.Number r8 = (java.lang.Number) r8
            float r6 = r8.floatValue()
            kotlin.jvm.functions.Function1 r8 = r5.$onStop
            float r7 = r7 - r6
            java.lang.Float r6 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r7)
            r8.invoke(r6)
            kotlin.jvm.functions.Function0 r6 = r5.$scrimOffset
            java.lang.Object r6 = r6.invoke()
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            java.lang.Object r7 = r0.invoke()
            java.lang.Number r7 = (java.lang.Number) r7
            float r7 = r7.floatValue()
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 >= 0) goto L81
            kotlin.jvm.functions.Function1 r5 = r5.$animateScrimOffset
            java.lang.Object r6 = r0.invoke()
            r5.invoke(r6)
        L81:
            r5 = 0
            java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.NotificationScrimNestedScrollConnectionKt$notificationScrimNestedScrollConnection$5$1.onStop(com.android.compose.nestedscroll.OnStopScope, float, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
