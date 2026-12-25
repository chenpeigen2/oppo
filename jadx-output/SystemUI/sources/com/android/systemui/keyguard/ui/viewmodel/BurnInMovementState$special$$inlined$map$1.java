package com.android.systemui.keyguard.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BurnInMovementState$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StateFlow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.BurnInMovementState$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.android.systemui.keyguard.ui.viewmodel.BurnInMovementState$special$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
            /*
                r10 = this;
                boolean r0 = r12 instanceof com.android.systemui.keyguard.ui.viewmodel.BurnInMovementState$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r12
                com.android.systemui.keyguard.ui.viewmodel.BurnInMovementState$special$$inlined$map$1$2$1 r0 = (com.android.systemui.keyguard.ui.viewmodel.BurnInMovementState$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.keyguard.ui.viewmodel.BurnInMovementState$special$$inlined$map$1$2$1 r0 = new com.android.systemui.keyguard.ui.viewmodel.BurnInMovementState$special$$inlined$map$1$2$1
                r0.<init>(r12)
            L18:
                java.lang.Object r12 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L31
                java.lang.Object r10 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
                java.lang.Object r10 = r0.L$1
                com.android.systemui.keyguard.ui.viewmodel.BurnInMovementState$special$$inlined$map$1$2$1 r10 = (com.android.systemui.keyguard.ui.viewmodel.BurnInMovementState$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r10
                kotlin.ResultKt.throwOnFailure(r12)
                goto L86
            L31:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
                r10 = 0
                return r10
            L38:
                kotlin.ResultKt.throwOnFailure(r12)
                kotlinx.coroutines.flow.FlowCollector r10 = r10.$this_unsafeFlow
                r12 = r11
                com.android.systemui.keyguard.shared.model.BurnInModel r12 = (com.android.systemui.keyguard.shared.model.BurnInModel) r12
                int r2 = r12.getTranslationX()
                float r2 = (float) r2
                int r12 = r12.getTranslationY()
                float r12 = (float) r12
                int r2 = java.lang.Float.floatToRawIntBits(r2)
                long r4 = (long) r2
                int r12 = java.lang.Float.floatToRawIntBits(r12)
                long r6 = (long) r12
                r12 = 32
                long r4 = r4 << r12
                r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r6 = r6 & r8
                long r4 = r4 | r6
                androidx.compose.ui.geometry.Offset r12 = androidx.compose.ui.geometry.Offset.m2828boximpl(r4)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r0.L$2 = r11
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r0.L$3 = r11
                r11 = 0
                r0.I$0 = r11
                r0.label = r3
                java.lang.Object r10 = r10.emit(r12, r0)
                if (r10 != r1) goto L86
                return r1
            L86:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.viewmodel.BurnInMovementState$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ BurnInMovementState$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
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
            default:
                StateFlow stateFlow2 = this.$this_unsafeTransform$inlined;
                BurnInMovementState$special$$inlined$map$2$2 burnInMovementState$special$$inlined$map$2$2 = new BurnInMovementState$special$$inlined$map$2$2();
                burnInMovementState$special$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = stateFlow2.collect(burnInMovementState$special$$inlined$map$2$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
