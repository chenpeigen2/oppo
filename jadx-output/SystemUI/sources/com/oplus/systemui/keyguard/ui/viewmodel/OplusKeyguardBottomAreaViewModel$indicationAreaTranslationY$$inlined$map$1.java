package com.oplus.systemui.keyguard.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardBottomAreaViewModel$indicationAreaTranslationY$$inlined$map$1 implements Flow {
    public /* synthetic */ int $defaultBurnInOffset$inlined;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ OplusKeyguardBottomAreaViewModel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardBottomAreaViewModel$indicationAreaTranslationY$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ int $defaultBurnInOffset$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ OplusKeyguardBottomAreaViewModel this$0;

        /* renamed from: com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardBottomAreaViewModel$indicationAreaTranslationY$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                int r0 = r6.$defaultBurnInOffset$inlined
                boolean r1 = r8 instanceof com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardBottomAreaViewModel$indicationAreaTranslationY$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r8
                com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardBottomAreaViewModel$indicationAreaTranslationY$$inlined$map$1$2$1 r1 = (com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardBottomAreaViewModel$indicationAreaTranslationY$$inlined$map$1.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardBottomAreaViewModel$indicationAreaTranslationY$$inlined$map$1$2$1 r1 = new com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardBottomAreaViewModel$indicationAreaTranslationY$$inlined$map$1$2$1
                r1.<init>(r8)
            L1a:
                java.lang.Object r8 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 1
                if (r3 == 0) goto L3a
                if (r3 != r4) goto L33
                java.lang.Object r6 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r1.L$1
                com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardBottomAreaViewModel$indicationAreaTranslationY$$inlined$map$1$2$1 r6 = (com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardBottomAreaViewModel$indicationAreaTranslationY$$inlined$map$1.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto L80
            L33:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L3a:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
                r3 = r7
                java.lang.Number r3 = (java.lang.Number) r3
                float r3 = r3.floatValue()
                com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardBottomAreaViewModel r6 = r6.this$0
                com.android.systemui.doze.util.BurnInHelperWrapper r6 = com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardBottomAreaViewModel.access$getBurnInHelperWrapper$p(r6)
                int r5 = r0 * 2
                r6.getClass()
                r6 = 0
                int r5 = com.android.systemui.doze.util.BurnInHelperKt.getBurnInOffset(r5, r6)
                int r5 = r5 - r0
                float r0 = (float) r5
                float r3 = r3 * r0
                java.lang.Float r0 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r3)
                java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r1.L$0 = r3
                java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r1.L$1 = r3
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r1.L$2 = r7
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r1.L$3 = r7
                r1.I$0 = r6
                r1.label = r4
                java.lang.Object r6 = r8.emit(r0, r1)
                if (r6 != r2) goto L80
                return r2
            L80:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardBottomAreaViewModel$indicationAreaTranslationY$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        OplusKeyguardBottomAreaViewModel oplusKeyguardBottomAreaViewModel = this.this$0;
        int i = this.$defaultBurnInOffset$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = oplusKeyguardBottomAreaViewModel;
        anonymousClass2.$defaultBurnInOffset$inlined = i;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
