package com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StealthModeDynamicViewModel$special$$inlined$map$1 implements Flow {
    public /* synthetic */ StateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ StealthModeDynamicViewModel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.StealthModeDynamicViewModel$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ StealthModeDynamicViewModel this$0;

        /* renamed from: com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.StealthModeDynamicViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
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
                boolean r0 = r14 instanceof com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.StealthModeDynamicViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r14
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.StealthModeDynamicViewModel$special$$inlined$map$1$2$1 r0 = (com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.StealthModeDynamicViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.StealthModeDynamicViewModel$special$$inlined$map$1$2$1 r0 = new com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.StealthModeDynamicViewModel$special$$inlined$map$1$2$1
                r0.<init>(r14)
            L18:
                java.lang.Object r14 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L38
                if (r2 != r4) goto L32
                java.lang.Object r12 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r12 = (kotlinx.coroutines.flow.FlowCollector) r12
                java.lang.Object r12 = r0.L$1
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.StealthModeDynamicViewModel$special$$inlined$map$1$2$1 r12 = (com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.StealthModeDynamicViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r12
                kotlin.ResultKt.throwOnFailure(r14)
                goto L94
            L32:
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
                return r3
            L38:
                kotlin.ResultKt.throwOnFailure(r14)
                kotlinx.coroutines.flow.FlowCollector r14 = r12.$this_unsafeFlow
                r2 = r13
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                boolean r5 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
                if (r5 == 0) goto L5b
                java.lang.String r5 = "Statusbar"
                boolean r5 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r5)
                if (r5 == 0) goto L5b
                java.lang.String r5 = "iconModel="
                java.lang.String r6 = "StealthModeDynamicViewModel-->"
                java.lang.String r7 = "SystemUi--Statusbar"
                com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0.m(r5, r6, r7, r2)
            L5b:
                if (r2 == 0) goto L70
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.StealthModeDynamicViewModel r12 = r12.this$0
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.DynamicIconModel r5 = com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.StealthModeDynamicViewModel.access$getDefaultIconModel$p(r12)
                long r9 = java.lang.System.currentTimeMillis()
                r11 = 255(0xff, float:3.57E-43)
                r6 = 0
                r7 = 0
                r8 = 0
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.DynamicIconModel r3 = com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.DynamicIconModel.copy$default(r5, r6, r7, r8, r9, r11)
            L70:
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
                r0.L$0 = r12
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r12
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
                r0.L$2 = r12
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14)
                r0.L$3 = r12
                r12 = 0
                r0.I$0 = r12
                r0.label = r4
                java.lang.Object r12 = r14.emit(r3, r0)
                if (r12 != r1) goto L94
                return r1
            L94:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.StealthModeDynamicViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        StateFlow stateFlow = this.$this_unsafeTransform$inlined;
        StealthModeDynamicViewModel stealthModeDynamicViewModel = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = stealthModeDynamicViewModel;
        VarHandle.storeStoreFence();
        Object objCollect = stateFlow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
