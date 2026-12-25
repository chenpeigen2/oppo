package com.android.systemui.statusbar.quickactions.av.ui.viewmodel;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SensorActivityViewModel$special$$inlined$map$4$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;

    /* renamed from: com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel$special$$inlined$map$4$2$1, reason: invalid class name */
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
            return SensorActivityViewModel$special$$inlined$map$4$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel$special$$inlined$map$4$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel$special$$inlined$map$4$2$1 r0 = (com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel$special$$inlined$map$4$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel$special$$inlined$map$4$2$1 r0 = new com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel$special$$inlined$map$4$2$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L33
            java.lang.Object r6 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            java.lang.Object r6 = r0.L$1
            com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel$special$$inlined$map$4$2$1 r6 = (com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel$special$$inlined$map$4$2.AnonymousClass1) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lbb
        L33:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L39:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.FlowCollector r6 = r6.$this_unsafeFlow
            r8 = r7
            java.util.List r8 = (java.util.List) r8
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r2 = new java.util.ArrayList
            r5 = 10
            int r5 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r8, r5)
            r2.<init>(r5)
            java.util.Iterator r8 = r8.iterator()
        L52:
            boolean r5 = r8.hasNext()
            if (r5 == 0) goto L66
            java.lang.Object r5 = r8.next()
            com.android.systemui.statusbar.quickactions.av.shared.model.SensorAccess r5 = (com.android.systemui.statusbar.quickactions.av.shared.model.SensorAccess) r5
            com.android.systemui.statusbar.quickactions.av.shared.model.Sensor r5 = r5.getSensor()
            r2.add(r5)
            goto L52
        L66:
            java.util.List r8 = kotlin.collections.CollectionsKt___CollectionsKt.distinct(r2)
            int r2 = r8.size()
            if (r2 == 0) goto L97
            if (r2 == r4) goto L7a
            r8 = 2131955554(0x7f130f62, float:1.9547639E38)
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)
            goto L97
        L7a:
            java.lang.Object r8 = kotlin.collections.CollectionsKt___CollectionsKt.first(r8)
            com.android.systemui.statusbar.quickactions.av.shared.model.Sensor r8 = (com.android.systemui.statusbar.quickactions.av.shared.model.Sensor) r8
            int r8 = r8.ordinal()
            if (r8 == 0) goto L90
            if (r8 != r4) goto L8c
            r8 = 2131955556(0x7f130f64, float:1.9547643E38)
            goto L93
        L8c:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r3
        L90:
            r8 = 2131955553(0x7f130f61, float:1.9547637E38)
        L93:
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)
        L97:
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r0.L$1 = r8
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$2 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$3 = r7
            r7 = 0
            r0.I$0 = r7
            r0.label = r4
            java.lang.Object r6 = r6.emit(r3, r0)
            if (r6 != r1) goto Lbb
            return r1
        Lbb:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel$special$$inlined$map$4$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
