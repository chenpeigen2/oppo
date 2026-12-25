package com.oplus.systemui.statusbar.clock.data;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ClockSecondsRepository$userAndModeAndDeadline$lambda$1$$inlined$map$1$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ int $userId$inlined;
    public /* synthetic */ ClockSecondsRepository this$0;

    /* renamed from: com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository$userAndModeAndDeadline$lambda$1$$inlined$map$1$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ClockSecondsRepository$userAndModeAndDeadline$lambda$1$$inlined$map$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository r0 = r7.this$0
            int r1 = r7.$userId$inlined
            boolean r2 = r9 instanceof com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository$userAndModeAndDeadline$lambda$1$$inlined$map$1$2.AnonymousClass1
            if (r2 == 0) goto L17
            r2 = r9
            com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository$userAndModeAndDeadline$lambda$1$$inlined$map$1$2$1 r2 = (com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository$userAndModeAndDeadline$lambda$1$$inlined$map$1$2.AnonymousClass1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository$userAndModeAndDeadline$lambda$1$$inlined$map$1$2$1 r2 = new com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository$userAndModeAndDeadline$lambda$1$$inlined$map$1$2$1
            r2.<init>(r9)
        L1c:
            java.lang.Object r9 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r2.label
            r5 = 1
            if (r4 == 0) goto L3c
            if (r4 != r5) goto L35
            java.lang.Object r7 = r2.L$3
            kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
            java.lang.Object r7 = r2.L$1
            com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository$userAndModeAndDeadline$lambda$1$$inlined$map$1$2$1 r7 = (com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository$userAndModeAndDeadline$lambda$1$$inlined$map$1$2.AnonymousClass1) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L81
        L35:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L3c:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.flow.FlowCollector r7 = r7.$this_unsafeFlow
            r9 = r8
            kotlin.Unit r9 = (kotlin.Unit) r9
            kotlin.Triple r9 = new kotlin.Triple
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
            int r6 = r0.getMode(r1)
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
            long r0 = r0.getDeadline(r1)
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            r9.<init>(r4, r6, r0)
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r2.L$0 = r0
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r2.L$1 = r0
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r2.L$2 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r2.L$3 = r8
            r8 = 0
            r2.I$0 = r8
            r2.label = r5
            java.lang.Object r7 = r7.emit(r9, r2)
            if (r7 != r3) goto L81
            return r3
        L81:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository$userAndModeAndDeadline$lambda$1$$inlined$map$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
