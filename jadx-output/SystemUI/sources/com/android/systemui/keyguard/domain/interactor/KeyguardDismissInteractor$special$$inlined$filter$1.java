package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.power.domain.interactor.PowerInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardDismissInteractor$special$$inlined$filter$1 implements Flow {
    public /* synthetic */ PowerInteractor $powerInteractor$inlined;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ KeyguardDismissInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor$special$$inlined$filter$1$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ PowerInteractor $powerInteractor$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ KeyguardDismissInteractor this$0;

        /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor$special$$inlined$filter$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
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

        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor r0 = r7.this$0
                boolean r1 = r9 instanceof com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor$special$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r9
                com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor$special$$inlined$filter$1$2$1 r1 = (com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor$special$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor$special$$inlined$filter$1$2$1 r1 = new com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor$special$$inlined$filter$1$2$1
                r1.<init>(r9)
            L1a:
                java.lang.Object r9 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 1
                if (r3 == 0) goto L3b
                if (r3 != r4) goto L34
                java.lang.Object r7 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r1.L$1
                com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor$special$$inlined$filter$1$2$1 r7 = (com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor$special$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto Lbb
            L34:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                r7 = 0
                return r7
            L3b:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r9 = r7.$this_unsafeFlow
                r3 = r8
                com.android.systemui.keyguard.shared.model.TrustModel r3 = (com.android.systemui.keyguard.shared.model.TrustModel) r3
                com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor r5 = com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor.access$getAlternateBouncerInteractor$p(r0)
                kotlinx.coroutines.flow.StateFlow r5 = r5.isVisible()
                java.lang.Object r5 = r5.getValue()
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor r0 = com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor.access$getPrimaryBouncerInteractor$p(r0)
                kotlinx.coroutines.flow.StateFlow r0 = r0.isShowing()
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                com.android.systemui.power.domain.interactor.PowerInteractor r7 = r7.$powerInteractor$inlined
                kotlinx.coroutines.flow.StateFlow r7 = r7.isInteractive()
                java.lang.Object r7 = r7.getValue()
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                r6 = 0
                if (r0 != 0) goto L7f
                if (r5 == 0) goto L7d
                goto L7f
            L7d:
                r0 = r6
                goto L80
            L7f:
                r0 = r4
            L80:
                if (r7 != 0) goto L8c
                com.android.keyguard.TrustGrantFlags r7 = r3.getFlags()
                int r7 = r7.mFlags
                r7 = r7 & 4
                if (r7 == 0) goto Lbb
            L8c:
                if (r0 != 0) goto L98
                com.android.keyguard.TrustGrantFlags r7 = r3.getFlags()
                boolean r7 = r7.dismissKeyguardRequested()
                if (r7 == 0) goto Lbb
            L98:
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r1.L$0 = r7
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r1.L$1 = r7
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r1.L$2 = r7
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r1.L$3 = r7
                r1.I$0 = r6
                r1.label = r4
                java.lang.Object r7 = r9.emit(r8, r1)
                if (r7 != r2) goto Lbb
                return r2
            Lbb:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor$special$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        KeyguardDismissInteractor keyguardDismissInteractor = this.this$0;
        PowerInteractor powerInteractor = this.$powerInteractor$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = keyguardDismissInteractor;
        anonymousClass2.$powerInteractor$inlined = powerInteractor;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
