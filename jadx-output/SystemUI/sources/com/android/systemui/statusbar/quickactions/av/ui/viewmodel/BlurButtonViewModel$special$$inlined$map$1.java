package com.android.systemui.statusbar.quickactions.av.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BlurButtonViewModel$special$$inlined$map$1 implements Flow {
    public /* synthetic */ StateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ BlurButtonViewModel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurButtonViewModel$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ BlurButtonViewModel this$0;

        /* renamed from: com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurButtonViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r17, kotlin.coroutines.Continuation r18) {
            /*
                r16 = this;
                r0 = r16
                r1 = r18
                boolean r2 = r1 instanceof com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurButtonViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r2 == 0) goto L17
                r2 = r1
                com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurButtonViewModel$special$$inlined$map$1$2$1 r2 = (com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurButtonViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r2
                int r3 = r2.label
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r5 = r3 & r4
                if (r5 == 0) goto L17
                int r3 = r3 - r4
                r2.label = r3
                goto L1c
            L17:
                com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurButtonViewModel$special$$inlined$map$1$2$1 r2 = new com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurButtonViewModel$special$$inlined$map$1$2$1
                r2.<init>(r1)
            L1c:
                java.lang.Object r1 = r2.result
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r4 = r2.label
                r5 = 0
                r6 = 1
                if (r4 == 0) goto L3d
                if (r4 != r6) goto L37
                java.lang.Object r0 = r2.L$3
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r0 = r2.L$1
                com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurButtonViewModel$special$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurButtonViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                kotlin.ResultKt.throwOnFailure(r1)
                goto La6
            L37:
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
                return r5
            L3d:
                kotlin.ResultKt.throwOnFailure(r1)
                kotlinx.coroutines.flow.FlowCollector r0 = r0.$this_unsafeFlow
                r1 = r17
                com.android.systemui.statusbar.quickactions.av.shared.model.DesktopEffectModel r1 = (com.android.systemui.statusbar.quickactions.av.shared.model.DesktopEffectModel) r1
                com.android.systemui.statusbar.quickactions.av.shared.model.BlurLevel r1 = r1.getBlurLevel()
                com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonUiState r7 = new com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonUiState
                com.android.systemui.statusbar.quickactions.av.shared.model.BlurLevel r4 = com.android.systemui.statusbar.quickactions.av.shared.model.BlurLevel.OFF
                r15 = 0
                if (r1 == r4) goto L53
                r8 = r6
                goto L54
            L53:
                r8 = r15
            L54:
                r4 = 2131952196(0x7f130244, float:1.9540828E38)
                java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4)
                kotlin.reflect.KProperty[] r4 = com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurButtonViewModel.$$delegatedProperties
                int r1 = r1.ordinal()
                if (r1 == 0) goto L74
                if (r1 == r6) goto L70
                r4 = 2
                if (r1 != r4) goto L6c
                r1 = 2131233618(0x7f080b52, float:1.8083379E38)
                goto L77
            L6c:
                kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
                return r5
            L70:
                r1 = 2131233620(0x7f080b54, float:1.8083383E38)
                goto L77
            L74:
                r1 = 2131233619(0x7f080b53, float:1.808338E38)
            L77:
                java.lang.Integer r13 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
                r14 = 28
                r10 = 0
                r11 = 0
                r12 = 0
                r7.<init>(r8, r9, r10, r11, r12, r13, r14)
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r17)
                r2.L$0 = r1
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r2.L$1 = r1
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r17)
                r2.L$2 = r1
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r2.L$3 = r1
                r2.I$0 = r15
                r2.label = r6
                java.lang.Object r0 = r0.emit(r7, r2)
                if (r0 != r3) goto La6
                return r3
            La6:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurButtonViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        StateFlow stateFlow = this.$this_unsafeTransform$inlined;
        BlurButtonViewModel blurButtonViewModel = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = blurButtonViewModel;
        VarHandle.storeStoreFence();
        Object objCollect = stateFlow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
