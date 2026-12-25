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
public final class DynamicIconSetViewModel$special$$inlined$map$2 implements Flow {
    public /* synthetic */ StateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ DynamicIconSetViewModel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicIconSetViewModel$special$$inlined$map$2$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ DynamicIconSetViewModel this$0;

        /* renamed from: com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicIconSetViewModel$special$$inlined$map$2$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
            /*
                r9 = this;
                boolean r0 = r11 instanceof com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicIconSetViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r11
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicIconSetViewModel$special$$inlined$map$2$2$1 r0 = (com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicIconSetViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicIconSetViewModel$special$$inlined$map$2$2$1 r0 = new com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicIconSetViewModel$special$$inlined$map$2$2$1
                r0.<init>(r11)
            L18:
                java.lang.Object r11 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L39
                if (r2 != r4) goto L33
                java.lang.Object r9 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                java.lang.Object r9 = r0.L$1
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicIconSetViewModel$special$$inlined$map$2$2$1 r9 = (com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicIconSetViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r9
                kotlin.ResultKt.throwOnFailure(r11)
                goto Lc7
            L33:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                return r3
            L39:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.flow.FlowCollector r9 = r9.$this_unsafeFlow
                r11 = r10
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.DynamicIconModel r11 = (com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.DynamicIconModel) r11
                boolean r2 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
                if (r2 == 0) goto L69
                java.lang.String r2 = "Statusbar"
                boolean r2 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
                if (r2 == 0) goto L69
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r5 = "tipFlow="
                r2.<init>(r5)
                r2.append(r11)
                java.lang.String r2 = r2.toString()
                java.lang.String r5 = "DynamicIconSetViewModel-->"
                java.lang.String r2 = r5.concat(r2)
                java.lang.String r5 = "SystemUi--Statusbar"
                android.util.Log.d(r5, r2)
            L69:
                if (r11 == 0) goto La3
                long r5 = r11.getTipDuration()
                r7 = 0
                int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r2 >= 0) goto L76
                goto L8c
            L76:
                long r5 = r11.getUpdateTime()
                long r7 = r11.getTipDuration()
                long r7 = r7 + r5
                long r5 = java.lang.System.currentTimeMillis()
                long r7 = r7 - r5
                r5 = 400(0x190, double:1.976E-321)
                int r2 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
                if (r2 < 0) goto L8b
                goto L8c
            L8b:
                r11 = r3
            L8c:
                if (r11 == 0) goto La3
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.TipModel r3 = new com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.TipModel
                int r2 = r11.getType()
                java.lang.String r5 = r11.getTipText()
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.IconSource r6 = r11.getIconSource()
                java.lang.String r11 = r11.getSlot()
                r3.<init>(r2, r5, r6, r11)
            La3:
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r0.L$0 = r11
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r11
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r0.L$2 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$3 = r10
                r10 = 0
                r0.I$0 = r10
                r0.label = r4
                java.lang.Object r9 = r9.emit(r3, r0)
                if (r9 != r1) goto Lc7
                return r1
            Lc7:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicIconSetViewModel$special$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        StateFlow stateFlow = this.$this_unsafeTransform$inlined;
        DynamicIconSetViewModel dynamicIconSetViewModel = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = dynamicIconSetViewModel;
        VarHandle.storeStoreFence();
        Object objCollect = stateFlow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
