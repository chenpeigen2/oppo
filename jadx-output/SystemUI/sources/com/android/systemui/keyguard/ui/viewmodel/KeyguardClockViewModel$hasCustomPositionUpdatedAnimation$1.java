package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class KeyguardClockViewModel$hasCustomPositionUpdatedAnimation$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        KeyguardClockViewModel$hasCustomPositionUpdatedAnimation$1 keyguardClockViewModel$hasCustomPositionUpdatedAnimation$1 = new KeyguardClockViewModel$hasCustomPositionUpdatedAnimation$1(3, (Continuation) obj3);
        keyguardClockViewModel$hasCustomPositionUpdatedAnimation$1.L$0 = (ClockController) obj;
        keyguardClockViewModel$hasCustomPositionUpdatedAnimation$1.Z$0 = zBooleanValue;
        return keyguardClockViewModel$hasCustomPositionUpdatedAnimation$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.L$0
            com.android.systemui.plugins.keyguard.ui.clocks.ClockController r0 = (com.android.systemui.plugins.keyguard.ui.clocks.ClockController) r0
            boolean r1 = r2.Z$0
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r2.label
            if (r2 != 0) goto L2e
            kotlin.ResultKt.throwOnFailure(r3)
            if (r1 == 0) goto L28
            if (r0 == 0) goto L28
            com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController r2 = r0.getLargeClock()
            if (r2 == 0) goto L28
            com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceConfig r2 = r2.getConfig()
            if (r2 == 0) goto L28
            boolean r2 = r2.getHasCustomPositionUpdatedAnimation()
            r3 = 1
            if (r2 != r3) goto L28
            goto L29
        L28:
            r3 = 0
        L29:
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r2
        L2e:
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r2)
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel$hasCustomPositionUpdatedAnimation$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
