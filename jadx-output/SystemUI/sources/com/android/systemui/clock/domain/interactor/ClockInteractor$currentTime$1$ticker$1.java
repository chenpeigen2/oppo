package com.android.systemui.clock.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ClockInteractor$currentTime$1$ticker$1 extends SuspendLambda implements Function2 {
    long J$0;
    long J$1;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ClockInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClockInteractor$currentTime$1$ticker$1(ClockInteractor clockInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = clockInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ClockInteractor$currentTime$1$ticker$1 clockInteractor$currentTime$1$ticker$1 = new ClockInteractor$currentTime$1$ticker$1(this.this$0, continuation);
        clockInteractor$currentTime$1$ticker$1.L$0 = obj;
        return clockInteractor$currentTime$1$ticker$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ClockInteractor$currentTime$1$ticker$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0046 A[PHI: r5
  0x0046: PHI (r5v1 long) = (r5v2 long), (r5v3 long) binds: [B:12:0x0043, B:9:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0066 -> B:11:0x0037). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r11.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L25
            if (r2 == r4) goto L1f
            if (r2 != r3) goto L18
            long r5 = r11.J$0
            kotlin.ResultKt.throwOnFailure(r12)
            goto L37
        L18:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            r11 = 0
            return r11
        L1f:
            long r5 = r11.J$0
            kotlin.ResultKt.throwOnFailure(r12)
            goto L46
        L25:
            kotlin.ResultKt.throwOnFailure(r12)
            com.android.systemui.clock.domain.interactor.ClockInteractor r12 = r11.this$0
            com.android.systemui.util.time.SystemClock r12 = com.android.systemui.clock.domain.interactor.ClockInteractor.access$getSystemClock$p(r12)
            com.android.systemui.util.time.SystemClockImpl r12 = (com.android.systemui.util.time.SystemClockImpl) r12
            r12.getClass()
            long r5 = java.lang.System.currentTimeMillis()
        L37:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            r11.L$0 = r0
            r11.J$0 = r5
            r11.label = r4
            java.lang.Object r12 = r0.emit(r12, r11)
            if (r12 != r1) goto L46
            goto L68
        L46:
            com.android.systemui.clock.domain.interactor.ClockInteractor r12 = r11.this$0
            com.android.systemui.util.time.SystemClock r12 = com.android.systemui.clock.domain.interactor.ClockInteractor.access$getSystemClock$p(r12)
            com.android.systemui.util.time.SystemClockImpl r12 = (com.android.systemui.util.time.SystemClockImpl) r12
            r12.getClass()
            long r7 = java.lang.System.currentTimeMillis()
            long r7 = r7 - r5
            r9 = 1000(0x3e8, double:4.94E-321)
            long r7 = r7 % r9
            long r9 = r9 - r7
            r11.L$0 = r0
            r11.J$0 = r5
            r11.J$1 = r7
            r11.label = r3
            java.lang.Object r12 = kotlinx.coroutines.DelayKt.delay(r9, r11)
            if (r12 != r1) goto L37
        L68:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.clock.domain.interactor.ClockInteractor$currentTime$1$ticker$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
