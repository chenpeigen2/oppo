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
public final class SecurePaymentDynamicViewModel$special$$inlined$map$1 implements Flow {
    public /* synthetic */ StateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ SecurePaymentDynamicViewModel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.SecurePaymentDynamicViewModel$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ SecurePaymentDynamicViewModel this$0;

        /* renamed from: com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.SecurePaymentDynamicViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r18, kotlin.coroutines.Continuation r19) {
            /*
                r17 = this;
                r0 = r17
                r1 = r19
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.SecurePaymentDynamicViewModel r2 = r0.this$0
                boolean r3 = r1 instanceof com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.SecurePaymentDynamicViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r3 == 0) goto L19
                r3 = r1
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.SecurePaymentDynamicViewModel$special$$inlined$map$1$2$1 r3 = (com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.SecurePaymentDynamicViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r3
                int r4 = r3.label
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                r6 = r4 & r5
                if (r6 == 0) goto L19
                int r4 = r4 - r5
                r3.label = r4
                goto L1e
            L19:
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.SecurePaymentDynamicViewModel$special$$inlined$map$1$2$1 r3 = new com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.SecurePaymentDynamicViewModel$special$$inlined$map$1$2$1
                r3.<init>(r1)
            L1e:
                java.lang.Object r1 = r3.result
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r5 = r3.label
                r6 = 0
                r7 = 1
                if (r5 == 0) goto L3f
                if (r5 != r7) goto L39
                java.lang.Object r0 = r3.L$3
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r0 = r3.L$1
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.SecurePaymentDynamicViewModel$special$$inlined$map$1$2$1 r0 = (com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.SecurePaymentDynamicViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                kotlin.ResultKt.throwOnFailure(r1)
                goto Lc4
            L39:
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
                return r6
            L3f:
                kotlin.ResultKt.throwOnFailure(r1)
                kotlinx.coroutines.flow.FlowCollector r0 = r0.$this_unsafeFlow
                r1 = r18
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                boolean r5 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
                if (r5 == 0) goto L63
                java.lang.String r5 = "Statusbar"
                boolean r5 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r5)
                if (r5 == 0) goto L63
                java.lang.String r5 = "iconModel="
                java.lang.String r8 = "SecurePaymentDynamicViewModel-->"
                java.lang.String r9 = "SystemUi--Statusbar"
                com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0.m(r1, r5, r8, r9)
            L63:
                switch(r1) {
                    case 1000: goto L67;
                    case 1001: goto L67;
                    case 1002: goto L67;
                    case 1003: goto L67;
                    case 1004: goto L67;
                    default: goto L66;
                }
            L66:
                goto La0
            L67:
                java.util.Map r5 = com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.SecurePaymentDynamicViewModel.access$getTexts$p(r2)
                java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
                java.lang.Object r5 = r5.get(r6)
                java.lang.String r5 = (java.lang.String) r5
                if (r5 != 0) goto L79
                java.lang.String r5 = ""
            L79:
                r11 = r5
                switch(r1) {
                    case 1000: goto L84;
                    case 1001: goto L84;
                    case 1002: goto L81;
                    case 1003: goto L81;
                    case 1004: goto L81;
                    default: goto L7d;
                }
            L7d:
                r5 = 0
            L7f:
                r12 = r5
                goto L87
            L81:
                r5 = 3000(0xbb8, double:1.482E-320)
                goto L7f
            L84:
                r5 = -1
                goto L7f
            L87:
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.DynamicIconModel r8 = new com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.DynamicIconModel
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.IconSource$StateLinkIconSource r14 = new com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.IconSource$StateLinkIconSource
                r14.<init>(r7)
                r14.iconState = r1
                java.lang.invoke.VarHandle.storeStoreFence()
                java.lang.String r15 = com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.SecurePaymentDynamicViewModel.access$getSlot$p(r2)
                r9 = 0
                r10 = 20
                r16 = r11
                r8.<init>(r9, r10, r11, r12, r14, r15, r16)
                r6 = r8
            La0:
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r18)
                r3.L$0 = r1
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
                r3.L$1 = r1
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r18)
                r3.L$2 = r1
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r3.L$3 = r1
                r1 = 0
                r3.I$0 = r1
                r3.label = r7
                java.lang.Object r0 = r0.emit(r6, r3)
                if (r0 != r4) goto Lc4
                return r4
            Lc4:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.SecurePaymentDynamicViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        StateFlow stateFlow = this.$this_unsafeTransform$inlined;
        SecurePaymentDynamicViewModel securePaymentDynamicViewModel = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = securePaymentDynamicViewModel;
        VarHandle.storeStoreFence();
        Object objCollect = stateFlow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
