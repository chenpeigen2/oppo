package com.android.systemui.statusbar.notification.promoted.domain.interactor;

import com.android.systemui.statusbar.notification.promoted.AODLowFrequencyModeDelayMs;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class AODPromotedNotificationInteractor$useLowFrequencyMode$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ AODLowFrequencyModeDelayMs $aodLowFrequencyModeDelayMs;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AODPromotedNotificationInteractor$useLowFrequencyMode$1$1(AODLowFrequencyModeDelayMs aODLowFrequencyModeDelayMs, Continuation continuation) {
        super(2, continuation);
        this.$aodLowFrequencyModeDelayMs = aODLowFrequencyModeDelayMs;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AODPromotedNotificationInteractor$useLowFrequencyMode$1$1 aODPromotedNotificationInteractor$useLowFrequencyMode$1$1 = new AODPromotedNotificationInteractor$useLowFrequencyMode$1$1(this.$aodLowFrequencyModeDelayMs, continuation);
        aODPromotedNotificationInteractor$useLowFrequencyMode$1$1.L$0 = obj;
        return aODPromotedNotificationInteractor$useLowFrequencyMode$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AODPromotedNotificationInteractor$useLowFrequencyMode$1$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
    
        if (r0.emit(r9, r8) != r1) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r8.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L28
            if (r2 == r5) goto L24
            if (r2 == r4) goto L20
            if (r2 != r3) goto L19
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5f
        L19:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            r8 = 0
            return r8
        L20:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4c
        L24:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L3b
        L28:
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = 0
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)
            r8.L$0 = r0
            r8.label = r5
            java.lang.Object r9 = r0.emit(r9, r8)
            if (r9 != r1) goto L3b
            goto L5e
        L3b:
            com.android.systemui.statusbar.notification.promoted.AODLowFrequencyModeDelayMs r9 = r8.$aodLowFrequencyModeDelayMs
            long r6 = r9.getValue()
            r8.L$0 = r0
            r8.label = r4
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r6, r8)
            if (r9 != r1) goto L4c
            goto L5e
        L4c:
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r8.L$0 = r2
            r8.label = r3
            java.lang.Object r8 = r0.emit(r9, r8)
            if (r8 != r1) goto L5f
        L5e:
            return r1
        L5f:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.promoted.domain.interactor.AODPromotedNotificationInteractor$useLowFrequencyMode$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
