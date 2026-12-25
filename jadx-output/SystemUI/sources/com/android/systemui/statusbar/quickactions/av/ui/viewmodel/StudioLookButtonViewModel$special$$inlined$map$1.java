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
public final class StudioLookButtonViewModel$special$$inlined$map$1 implements Flow {
    public /* synthetic */ StateFlow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.quickactions.av.ui.viewmodel.StudioLookButtonViewModel$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.android.systemui.statusbar.quickactions.av.ui.viewmodel.StudioLookButtonViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
            /*
                r12 = this;
                boolean r0 = r14 instanceof com.android.systemui.statusbar.quickactions.av.ui.viewmodel.StudioLookButtonViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r14
                com.android.systemui.statusbar.quickactions.av.ui.viewmodel.StudioLookButtonViewModel$special$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.quickactions.av.ui.viewmodel.StudioLookButtonViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.quickactions.av.ui.viewmodel.StudioLookButtonViewModel$special$$inlined$map$1$2$1 r0 = new com.android.systemui.statusbar.quickactions.av.ui.viewmodel.StudioLookButtonViewModel$special$$inlined$map$1$2$1
                r0.<init>(r14)
            L18:
                java.lang.Object r14 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L31
                java.lang.Object r12 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r12 = (kotlinx.coroutines.flow.FlowCollector) r12
                java.lang.Object r12 = r0.L$1
                com.android.systemui.statusbar.quickactions.av.ui.viewmodel.StudioLookButtonViewModel$special$$inlined$map$1$2$1 r12 = (com.android.systemui.statusbar.quickactions.av.ui.viewmodel.StudioLookButtonViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r12
                kotlin.ResultKt.throwOnFailure(r14)
                goto L93
            L31:
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
                r12 = 0
                return r12
            L38:
                kotlin.ResultKt.throwOnFailure(r14)
                kotlinx.coroutines.flow.FlowCollector r12 = r12.$this_unsafeFlow
                r14 = r13
                com.android.systemui.statusbar.quickactions.av.shared.model.DesktopEffectModel r14 = (com.android.systemui.statusbar.quickactions.av.shared.model.DesktopEffectModel) r14
                boolean r2 = r14.getFaceRetouch()
                boolean r14 = r14.getPortraitRelight()
                int r14 = r14 + r2
                com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonUiState r4 = new com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonUiState
                r2 = 0
                if (r14 <= 0) goto L50
                r5 = r3
                goto L51
            L50:
                r5 = r2
            L51:
                r6 = 2131952210(0x7f130252, float:1.9540856E38)
                java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
                r7 = 2131952211(0x7f130253, float:1.9540858E38)
                java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r7)
                java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r14)
                r14 = 2131233624(0x7f080b58, float:1.808339E38)
                java.lang.Integer r10 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r14)
                r11 = 16
                r9 = 0
                r4.<init>(r5, r6, r7, r8, r9, r10, r11)
                java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
                r0.L$0 = r14
                java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r14
                java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
                r0.L$2 = r13
                java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
                r0.L$3 = r13
                r0.I$0 = r2
                r0.label = r3
                java.lang.Object r12 = r12.emit(r4, r0)
                if (r12 != r1) goto L93
                return r1
            L93:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.quickactions.av.ui.viewmodel.StudioLookButtonViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        StateFlow stateFlow = this.$this_unsafeTransform$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        VarHandle.storeStoreFence();
        Object objCollect = stateFlow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
