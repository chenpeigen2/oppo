package com.oplus.systemui.palmunlock.domain;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PalmStateInteractorImpl$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StateFlow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.palmunlock.domain.PalmStateInteractorImpl$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.oplus.systemui.palmunlock.domain.PalmStateInteractorImpl$special$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.oplus.systemui.palmunlock.domain.PalmStateInteractorImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r6
                com.oplus.systemui.palmunlock.domain.PalmStateInteractorImpl$special$$inlined$map$1$2$1 r0 = (com.oplus.systemui.palmunlock.domain.PalmStateInteractorImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.oplus.systemui.palmunlock.domain.PalmStateInteractorImpl$special$$inlined$map$1$2$1 r0 = new com.oplus.systemui.palmunlock.domain.PalmStateInteractorImpl$special$$inlined$map$1$2$1
                r0.<init>(r6)
            L18:
                java.lang.Object r6 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L31
                java.lang.Object r4 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                java.lang.Object r4 = r0.L$1
                com.oplus.systemui.palmunlock.domain.PalmStateInteractorImpl$special$$inlined$map$1$2$1 r4 = (com.oplus.systemui.palmunlock.domain.PalmStateInteractorImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                kotlin.ResultKt.throwOnFailure(r6)
                goto L6c
            L31:
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
                r4 = 0
                return r4
            L38:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.flow.FlowCollector r4 = r4.$this_unsafeFlow
                r6 = r5
                com.oplus.systemui.palmunlock.data.PalmStateModel r6 = (com.oplus.systemui.palmunlock.data.PalmStateModel) r6
                boolean r6 = r6.getUnlockSwitchEnabled()
                java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r0.L$2 = r5
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                r0.L$3 = r5
                r5 = 0
                r0.I$0 = r5
                r0.label = r3
                java.lang.Object r4 = r4.emit(r6, r0)
                if (r4 != r1) goto L6c
                return r1
            L6c:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.palmunlock.domain.PalmStateInteractorImpl$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                StateFlow stateFlow = this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = stateFlow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                StateFlow stateFlow2 = this.$this_unsafeTransform$inlined;
                PalmStateInteractorImpl$special$$inlined$map$10$2 palmStateInteractorImpl$special$$inlined$map$10$2 = new PalmStateInteractorImpl$special$$inlined$map$10$2();
                palmStateInteractorImpl$special$$inlined$map$10$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = stateFlow2.collect(palmStateInteractorImpl$special$$inlined$map$10$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 2:
                StateFlow stateFlow3 = this.$this_unsafeTransform$inlined;
                PalmStateInteractorImpl$special$$inlined$map$11$2 palmStateInteractorImpl$special$$inlined$map$11$2 = new PalmStateInteractorImpl$special$$inlined$map$11$2();
                palmStateInteractorImpl$special$$inlined$map$11$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect3 = stateFlow3.collect(palmStateInteractorImpl$special$$inlined$map$11$2, continuation);
                if (objCollect3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 3:
                StateFlow stateFlow4 = this.$this_unsafeTransform$inlined;
                PalmStateInteractorImpl$special$$inlined$map$2$2 palmStateInteractorImpl$special$$inlined$map$2$2 = new PalmStateInteractorImpl$special$$inlined$map$2$2();
                palmStateInteractorImpl$special$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect4 = stateFlow4.collect(palmStateInteractorImpl$special$$inlined$map$2$2, continuation);
                if (objCollect4 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 4:
                StateFlow stateFlow5 = this.$this_unsafeTransform$inlined;
                PalmStateInteractorImpl$special$$inlined$map$3$2 palmStateInteractorImpl$special$$inlined$map$3$2 = new PalmStateInteractorImpl$special$$inlined$map$3$2();
                palmStateInteractorImpl$special$$inlined$map$3$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect5 = stateFlow5.collect(palmStateInteractorImpl$special$$inlined$map$3$2, continuation);
                if (objCollect5 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 5:
                StateFlow stateFlow6 = this.$this_unsafeTransform$inlined;
                PalmStateInteractorImpl$special$$inlined$map$4$2 palmStateInteractorImpl$special$$inlined$map$4$2 = new PalmStateInteractorImpl$special$$inlined$map$4$2();
                palmStateInteractorImpl$special$$inlined$map$4$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect6 = stateFlow6.collect(palmStateInteractorImpl$special$$inlined$map$4$2, continuation);
                if (objCollect6 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 6:
                StateFlow stateFlow7 = this.$this_unsafeTransform$inlined;
                PalmStateInteractorImpl$special$$inlined$map$5$2 palmStateInteractorImpl$special$$inlined$map$5$2 = new PalmStateInteractorImpl$special$$inlined$map$5$2();
                palmStateInteractorImpl$special$$inlined$map$5$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect7 = stateFlow7.collect(palmStateInteractorImpl$special$$inlined$map$5$2, continuation);
                if (objCollect7 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 7:
                StateFlow stateFlow8 = this.$this_unsafeTransform$inlined;
                PalmStateInteractorImpl$special$$inlined$map$6$2 palmStateInteractorImpl$special$$inlined$map$6$2 = new PalmStateInteractorImpl$special$$inlined$map$6$2();
                palmStateInteractorImpl$special$$inlined$map$6$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect8 = stateFlow8.collect(palmStateInteractorImpl$special$$inlined$map$6$2, continuation);
                if (objCollect8 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 8:
                StateFlow stateFlow9 = this.$this_unsafeTransform$inlined;
                PalmStateInteractorImpl$special$$inlined$map$7$2 palmStateInteractorImpl$special$$inlined$map$7$2 = new PalmStateInteractorImpl$special$$inlined$map$7$2();
                palmStateInteractorImpl$special$$inlined$map$7$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect9 = stateFlow9.collect(palmStateInteractorImpl$special$$inlined$map$7$2, continuation);
                if (objCollect9 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 9:
                StateFlow stateFlow10 = this.$this_unsafeTransform$inlined;
                PalmStateInteractorImpl$special$$inlined$map$8$2 palmStateInteractorImpl$special$$inlined$map$8$2 = new PalmStateInteractorImpl$special$$inlined$map$8$2();
                palmStateInteractorImpl$special$$inlined$map$8$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect10 = stateFlow10.collect(palmStateInteractorImpl$special$$inlined$map$8$2, continuation);
                if (objCollect10 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                StateFlow stateFlow11 = this.$this_unsafeTransform$inlined;
                PalmStateInteractorImpl$special$$inlined$map$9$2 palmStateInteractorImpl$special$$inlined$map$9$2 = new PalmStateInteractorImpl$special$$inlined$map$9$2();
                palmStateInteractorImpl$special$$inlined$map$9$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect11 = stateFlow11.collect(palmStateInteractorImpl$special$$inlined$map$9$2, continuation);
                if (objCollect11 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
