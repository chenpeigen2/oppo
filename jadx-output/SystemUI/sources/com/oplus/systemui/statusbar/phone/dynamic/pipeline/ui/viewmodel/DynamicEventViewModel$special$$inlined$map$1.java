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
public final class DynamicEventViewModel$special$$inlined$map$1 implements Flow {
    public /* synthetic */ StateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ DynamicEventViewModel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicEventViewModel$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ DynamicEventViewModel this$0;

        /* renamed from: com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicEventViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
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
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicEventViewModel r2 = r0.this$0
                boolean r3 = r1 instanceof com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicEventViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r3 == 0) goto L19
                r3 = r1
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicEventViewModel$special$$inlined$map$1$2$1 r3 = (com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicEventViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r3
                int r4 = r3.label
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                r6 = r4 & r5
                if (r6 == 0) goto L19
                int r4 = r4 - r5
                r3.label = r4
                goto L1e
            L19:
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicEventViewModel$special$$inlined$map$1$2$1 r3 = new com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicEventViewModel$special$$inlined$map$1$2$1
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
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicEventViewModel$special$$inlined$map$1$2$1 r0 = (com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicEventViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                kotlin.ResultKt.throwOnFailure(r1)
                goto La7
            L39:
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
                return r6
            L3f:
                kotlin.ResultKt.throwOnFailure(r1)
                kotlinx.coroutines.flow.FlowCollector r0 = r0.$this_unsafeFlow
                r1 = r18
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.data.dynamicevent.DynamicEvent r1 = (com.oplus.systemui.statusbar.phone.dynamic.pipeline.data.dynamicevent.DynamicEvent) r1
                if (r1 == 0) goto L83
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.DynamicIconModel r8 = new com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.DynamicIconModel
                java.lang.String r11 = r1.getText()
                int r5 = r1.getShowType()
                if (r5 == 0) goto L65
                if (r5 == r7) goto L62
                r6 = 2
                if (r5 == r6) goto L65
                r6 = 3
                if (r5 == r6) goto L62
                r5 = 0
            L60:
                r12 = r5
                goto L68
            L62:
                r5 = 3000(0xbb8, double:1.482E-320)
                goto L60
            L65:
                r5 = -1
                goto L60
            L68:
                com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.IconSource$DrawableIconSource r14 = new com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.IconSource$DrawableIconSource
                android.graphics.drawable.Drawable r5 = r1.getDrawable()
                boolean r6 = r1.isIconTint
                r14.<init>(r5, r6)
                java.lang.String r15 = com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicEventViewModel.access$getSlot$p(r2)
                java.lang.String r16 = r1.getDesc()
                r9 = 100
                r10 = 20
                r8.<init>(r9, r10, r11, r12, r14, r15, r16)
                r6 = r8
            L83:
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
                if (r0 != r4) goto La7
                return r4
            La7:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicEventViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        StateFlow stateFlow = this.$this_unsafeTransform$inlined;
        DynamicEventViewModel dynamicEventViewModel = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = dynamicEventViewModel;
        VarHandle.storeStoreFence();
        Object objCollect = stateFlow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
