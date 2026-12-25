package com.oplus.systemui.statusbar.clock.data;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ClockSecondsRepository$legacyClockSeconds$lambda$4$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ int $userId$inlined;
    public /* synthetic */ ClockSecondsRepository this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository$legacyClockSeconds$lambda$4$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ int $userId$inlined;
        public /* synthetic */ ClockSecondsRepository this$0;

        /* renamed from: com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository$legacyClockSeconds$lambda$4$$inlined$map$1$2$1, reason: invalid class name */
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
                return AnonymousClass2.this.emit(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository$legacyClockSeconds$lambda$4$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r8
                com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository$legacyClockSeconds$lambda$4$$inlined$map$1$2$1 r0 = (com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository$legacyClockSeconds$lambda$4$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository$legacyClockSeconds$lambda$4$$inlined$map$1$2$1 r0 = new com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository$legacyClockSeconds$lambda$4$$inlined$map$1$2$1
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L31
                java.lang.Object r6 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r0.L$1
                com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository$legacyClockSeconds$lambda$4$$inlined$map$1$2$1 r6 = (com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository$legacyClockSeconds$lambda$4$$inlined$map$1.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto L7b
            L31:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L38:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
                r2 = r7
                kotlin.Unit r2 = (kotlin.Unit) r2
                com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository r2 = r6.this$0
                com.android.systemui.util.settings.SecureSettings r2 = com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository.access$getSecureSettings$p(r2)
                java.lang.String r4 = "clock_seconds"
                int r6 = r6.$userId$inlined
                r5 = 0
                int r6 = r2.getIntForUser(r4, r5, r6)
                if (r6 == 0) goto L53
                r6 = r3
                goto L54
            L53:
                r6 = r5
            L54:
                java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$2 = r7
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$3 = r7
                r0.I$0 = r5
                r0.label = r3
                java.lang.Object r6 = r8.emit(r6, r0)
                if (r6 != r1) goto L7b
                return r1
            L7b:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository$legacyClockSeconds$lambda$4$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                ClockSecondsRepository clockSecondsRepository = this.this$0;
                int i = this.$userId$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = clockSecondsRepository;
                anonymousClass2.$userId$inlined = i;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Flow flow2 = this.$this_unsafeTransform$inlined;
                int i2 = this.$userId$inlined;
                ClockSecondsRepository clockSecondsRepository2 = this.this$0;
                ClockSecondsRepository$userAndModeAndDeadline$lambda$1$$inlined$map$1$2 clockSecondsRepository$userAndModeAndDeadline$lambda$1$$inlined$map$1$2 = new ClockSecondsRepository$userAndModeAndDeadline$lambda$1$$inlined$map$1$2();
                clockSecondsRepository$userAndModeAndDeadline$lambda$1$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                clockSecondsRepository$userAndModeAndDeadline$lambda$1$$inlined$map$1$2.$userId$inlined = i2;
                clockSecondsRepository$userAndModeAndDeadline$lambda$1$$inlined$map$1$2.this$0 = clockSecondsRepository2;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(clockSecondsRepository$userAndModeAndDeadline$lambda$1$$inlined$map$1$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
